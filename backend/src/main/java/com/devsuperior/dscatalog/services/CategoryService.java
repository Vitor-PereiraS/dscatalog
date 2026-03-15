package com.devsuperior.dscatalog.services;

import com.devsuperior.dscatalog.dto.CategoryDTO;
import com.devsuperior.dscatalog.endities.Category;
import com.devsuperior.dscatalog.repositores.CategoryRepository;
import com.devsuperior.dscatalog.services.exceptions.EntityNotyFundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository repository;

    @Transactional(readOnly = true)
    public List<CategoryDTO> findAll(){
        List<Category> list = repository.findAll();

        return  list.stream().map(x -> new CategoryDTO(x)).collect(Collectors.toList());

    }

    @Transactional(readOnly = true)
    public CategoryDTO findByid(Long id) {
       Category obj = repository.findById(id).orElseThrow(()-> new EntityNotyFundException("entity not found"));
       return new CategoryDTO(obj);
    }
}
