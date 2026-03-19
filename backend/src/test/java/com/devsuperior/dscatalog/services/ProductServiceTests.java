package com.devsuperior.dscatalog.services;

import com.devsuperior.dscatalog.dto.ProductDTO;
import com.devsuperior.dscatalog.endities.Category;
import com.devsuperior.dscatalog.endities.Product;
import com.devsuperior.dscatalog.repositories.CategoryRepository;
import com.devsuperior.dscatalog.repositories.ProductRepository;
import com.devsuperior.dscatalog.services.exceptions.DatabaseException;
import com.devsuperior.dscatalog.services.exceptions.ResourceNotFoundException;
import com.devsuperior.dscatalog.tests.Factory;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;


import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.stubbing.Answer;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTests {

    @InjectMocks
    private ProductService service;

    @Mock
    private ProductRepository repository;

    @Mock
    private CategoryRepository categoryRepository;

    private long existentId;
    private long nonExistentId;
    private long dependentId;
    private PageImpl<Product> page;
    private Product product;
    private ProductDTO productDTO;
    private Category category;

    @BeforeEach
    void setUp() throws Exception {
        existentId = 1L;
        nonExistentId = 1000L;
        dependentId = 3L;
        product = Factory.createProduct();
        productDTO = Factory.creacreateProductDTO();
        page = new PageImpl<>(List.of(product));
        category = Factory.createCategory();



    //Mockito.when(repository.save(ArgumentMatchers.any())).thenReturn((product));

    //Mockito.when((repository.findById(existentId))).thenReturn(Optional.of(product));
    //Mockito.when((repository.findById(nonExistentId))).thenReturn(Optional.empty());


        // NÃO configurar stubs aqui, a menos que sejam usados por TODOS os testes
        // Vamos configurar em cada teste especificamente
    }
    @Test
    public void findByIdShouldReturnProductDTOWhenIdExists() {
        Mockito.when((repository.findById(existentId))).thenReturn(Optional.of(product));

        ProductDTO result = service.findByid(existentId);

        Assertions.assertNotNull(result);
    }

    @Test
    public void findByIdShouldThrowResourceNotFoundExceptionWhenIdDoesNotExist() {
        Mockito.when((repository.findById(nonExistentId))).thenReturn(Optional.empty());

        Assertions.assertThrows(ResourceNotFoundException.class, () -> {
            ProductDTO result = service.findByid(nonExistentId);
        });

    }

    @Test
    public void updateShouldRetornProductDTOWhenIdExists() {
        Mockito.when(repository.getReferenceById(existentId)).thenReturn(product);
        Mockito.when(repository.save(ArgumentMatchers.any())).thenReturn(product);

        Mockito.when(categoryRepository.getReferenceById(existentId))
                .thenReturn(category);

        ProductDTO result = service.update(existentId, productDTO);

        Assertions.assertNotNull(result);
    }

    @Test
    public void updateShouldThrowResourceNotfoundExceptionWhenIdDoesNotExist() {
        Mockito.when(repository.getReferenceById(nonExistentId)).thenThrow(EntityNotFoundException.class);

        Assertions.assertThrows(ResourceNotFoundException.class, () -> {
            service.update(nonExistentId, productDTO);
        });

    }

    @Test
    public void findAllPagedShouldReturnPage() {

        Mockito.when(repository.findAll((Pageable)ArgumentMatchers.any())).thenReturn(page);

        Pageable pageable = PageRequest.of(0,1);

        Page<ProductDTO> result = service.findAllPaged(pageable);

        Assertions.assertNotNull(result);
        Mockito.verify(repository).findAll(pageable);
    }


    @Test
    public void deleteShouldDoNothingWhenIdExists() {

        Mockito.when(repository.existsById(existentId)).thenReturn(true);


        Assertions.assertDoesNotThrow(() -> {
            service.delete(existentId);
        });


        Mockito.verify(repository, Mockito.times(1)).deleteById(existentId);
    }

    @Test
    public void deleteShouldThrowResourceNotFoundExceptionWhenIdDoesNotExist() {

        Mockito.when(repository.existsById(nonExistentId)).thenReturn(false);


        Assertions.assertThrows(ResourceNotFoundException.class, () -> {
            service.delete(nonExistentId);
        });


        Mockito.verify(repository, Mockito.never()).deleteById(Mockito.anyLong());
    }

    @Test
    public void deleteShouldThrowDatabaseExceptionWhenDataIntegrityViolation() {

        Mockito.when(repository.existsById(dependentId)).thenReturn(true);


        Mockito.doThrow(DataIntegrityViolationException.class)
                .when(repository).deleteById(dependentId);

        Assertions.assertThrows(DatabaseException.class, () -> {
            service.delete(dependentId);
        });


        Mockito.verify(repository, Mockito.times(1)).existsById(dependentId);

        Mockito.verify(repository, Mockito.times(1)).deleteById(dependentId);
    }


}