package com.restaurant.controller;

import com.restaurant.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller()
public class ProductController {

    @GetMapping("/bai4/products")
    public String getProductList(
            @RequestParam("category") String category ,
            @RequestParam("limit") String limit, ModelMap modelMap
    ){
        int limitValue = 0;
        try{
            limitValue = Integer.parseInt(limit);
        }catch (NumberFormatException e){
            modelMap.addAttribute("message","Loi :nhap so ko dung");
            return "productList";
        }
    modelMap.addAttribute("category",category);
        modelMap.addAttribute("limit",limit);
        modelMap.addAttribute("message","thanh cong");
    return "productList";
    }



}