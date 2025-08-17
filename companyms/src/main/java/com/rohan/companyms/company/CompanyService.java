package com.rohan.companyms.company;

import java.util.List;

public interface CompanyService {
    List<Company> getAllComapany();

    void CreateCompanies(Company company);

    boolean deleteCompanyService(Long id);

    Company getCompanyByid(Long id);

    boolean updateCompany(Long id, Company company);
}
