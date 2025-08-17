package com.rohan.companyms.company.Impl;

import com.rohan.companyms.company.Company;
import com.rohan.companyms.company.CompanyRepository;
import com.rohan.companyms.company.CompanyService;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {

    private CompanyRepository ComRepo;


    public CompanyServiceImpl(CompanyRepository comRepo) {
        ComRepo = comRepo;
    }

    @Override
    public List<Company> getAllComapany() {
        return ComRepo.findAll();
    }

    @Override
    public void CreateCompanies(Company company) {
        try{
            ComRepo.save(company);
        }catch (ObjectOptimisticLockingFailureException e){
            System.out.println(e);
        }
    }

    @Override
    public boolean deleteCompanyService(Long id) {
        try {
            ComRepo.deleteById(id);
            return true;
        }catch(Exception e){

            return false;
        }
    }

    @Override
    public Company getCompanyByid(Long id) {
        return ComRepo.findById(id).orElse(null);
    }

    @Override
    public boolean updateCompany(Long id, Company company) {
        Optional<Company> optionalCompany = ComRepo.findById(id);


        if(optionalCompany.isPresent()){
            Company companyUpdated = optionalCompany.get();
            companyUpdated.setDescription(company.getDescription());
            companyUpdated.setName(company.getName());

            ComRepo.save(companyUpdated);
            return true;

        }else{
            return false;
        }

    }
}
