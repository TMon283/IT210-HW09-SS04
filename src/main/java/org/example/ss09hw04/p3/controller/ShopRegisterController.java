package org.example.ss09hw04.p3.controller;

import org.example.ss09hw04.p3.model.ShopRegister;
import org.example.ss09hw04.p3.service.ShopService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@SessionAttributes("shopRegister")
public class ShopRegisterController {

    private final ShopService shopService;

    public ShopRegisterController(ShopService shopService) {
        this.shopService = shopService;
    }

    @ModelAttribute("shopRegister")
    public ShopRegister initForm() {
        return new ShopRegister();
    }

    @PostMapping("/step1")
    public String step1(@ModelAttribute("shopRegister") ShopRegister shopRegister,
                        @RequestParam String fullName,
                        @RequestParam String email) {
        shopRegister.setFullName(fullName);
        shopRegister.setEmail(email);
        return "step2-form";
    }

    @PostMapping("/step2")
    public String step2(@ModelAttribute("shopRegister") ShopRegister shopRegister,
                        @RequestParam String shopName,
                        @RequestParam String shopAddress) {
        shopRegister.setShopName(shopName);
        shopRegister.setShopAddress(shopAddress);
        return "step3-confirm";
    }

    @PostMapping("/step3")
    public String step3(@ModelAttribute("shopRegister") ShopRegister shopRegister,
                        SessionStatus sessionStatus) {
        shopService.save(shopRegister);
        sessionStatus.setComplete();
        return "success-page";
    }
}
