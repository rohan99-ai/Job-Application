package com.rohan.companyms.company;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CompanyController {

    CompanyService ComSer;

    public CompanyController(CompanyService comSer) {
        ComSer = comSer;
    }

    @GetMapping("/companies")
    public List<Company> getAllCompany(){
        return ComSer.getAllComapany();
    }

    @GetMapping("/companies/{id}")
    public ResponseEntity<Company> getCompanybyId(@PathVariable Long id){
        Company company = ComSer.getCompanyByid(id);

        if(company != null)

            return new ResponseEntity<>(company, HttpStatus.OK);

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PostMapping("/companies")
    public ResponseEntity<String> CreatCompanies(@RequestBody Company company){
        ComSer.CreateCompanies(company);
        return new ResponseEntity<>("Company created", HttpStatus.CREATED);
    }

    @PutMapping("companies/{id}")
    public ResponseEntity<String> UpdateCompanyById(@PathVariable Long id,@RequestBody Company company){
        boolean Updated = ComSer.updateCompany(id, company);

        if(Updated) {
            return new ResponseEntity<>("Updated Successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/companies/{id}")
    public ResponseEntity<String> DeleteJobById(@PathVariable Long id){
        boolean Deleted = ComSer.deleteCompanyService(id);

        if(Deleted) {
            return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }




}
