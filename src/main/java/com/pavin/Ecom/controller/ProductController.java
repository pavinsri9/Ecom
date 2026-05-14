package com.pavin.Ecom.controller;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.pavin.Ecom.model.Product;
import com.pavin.Ecom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.image.Kernel;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;


    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }
//
//    @GetMapping("/product/{productID}")
//    public ResponseEntity<Product> getProductByID(@PathVariable int productID) {
//        Product product = service.getProductByID(productID);
//
//        if (product != null)
//            return new ResponseEntity<>(product, HttpStatus.OK);
//        else
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }
//
//    @GetMapping("/product/{productId}/image")
//    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId)
//    {
//        try {
//            Product product = service.getProductByID(productId);
//
//            byte[] imageFile = product.getImageData();
//            return ResponseEntity.ok()
//                    .contentType(MediaType.valueOf(product.getImageType()))
//                    .body(imageFile);
//        }
//        catch (Exception e)
//        {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//
//    }
//
//
//    @PostMapping("/product")
//    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile) {
//
//        try {
//            Product product1 = service.addProduct(product, imageFile);
//            return new ResponseEntity<>(product1, HttpStatus.CREATED);
//        } catch (Exception e) {
//            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//
//    @PutMapping("/product/{id}")
//    public ResponseEntity<String> updateProduct(@PathVariable int id,
//                                                @RequestPart Product product,
//                                                @RequestPart MultipartFile imageFile)
//    {
//        try {
//            Product product1 = service.updateProduct(id, product,imageFile);
//        }
//        catch (Exception e)
//        {
//            return new ResponseEntity<>("failed to update",HttpStatus.BAD_REQUEST);
//        }
//
//        if(product != null)
//            return new ResponseEntity<>("updated the product", HttpStatus.OK);
//        else
//            return new ResponseEntity<>("failed to update",HttpStatus.BAD_REQUEST);
//    }
//
//    @DeleteMapping("/product/{productID}")
//    public ResponseEntity<String> deleteProduct(@PathVariable int productID)
//    {
//        Product product = service.getProductByID(productID);
//        if(product != null)
//        {
//            service.deleteProduct(productID);
//            return new ResponseEntity<>("Deleted",HttpStatus.OK);
//        }
//        else
//            return new ResponseEntity<>("product not found",HttpStatus.NOT_FOUND);
//    }
//
//    @GetMapping("/product/search")
//    public ResponseEntity<List<Product>> searchKeywors(String keyword)
//    {
//        System.out.println("Search keyword "+ keyword);
//        List<Product> product = service.secrchKeyword(keyword);
//        return new ResponseEntity<>(product,HttpStatus.OK);
//    }
}
