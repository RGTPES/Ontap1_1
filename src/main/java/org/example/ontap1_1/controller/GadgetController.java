package org.example.ontap1_1.controller;

import jakarta.validation.Valid;
import org.example.ontap1_1.dto.GadgetDTO;
import org.example.ontap1_1.model.Gadget;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping
public class GadgetController {
    List<Gadget> gadgetsList = new ArrayList<Gadget>(
            Arrays.asList(new Gadget(
                    1L,"IP13","IP", 13 , "a"
            ))
    );
    @GetMapping
    public String home(Model model) {
        model.addAttribute("gadgets", gadgetsList);
        return "gadget-list";
    }
    @GetMapping("/add-form")
    public String Add(Model model){
        model.addAttribute("gadgetDTO", new GadgetDTO());
        return "add-form";
    }
    @PostMapping("/handle-submit")
    public String handelAdd(@Valid @ModelAttribute(name ="gadgetDTO") GadgetDTO gadgetDTO,
                            BindingResult bindingResult, Model model
    ){
    Gadget gadget = gadgetsList.stream().max(Comparator.comparingLong(Gadget::getId)).orElse(null);
    if(bindingResult.hasErrors()){
        return "add-form";
    }
    Long newId = gadget == null ? 1 : gadget.getId()+ 1;
    Gadget newGadget = new Gadget(
            newId,
            gadgetDTO.getProductName(),
            gadgetDTO.getBrand(),
            gadgetDTO.getStockQuantity(),
            gadgetDTO.getProductImage()
    );

    gadgetsList.add(newGadget);
    return ("redirect:/");
    }

}
