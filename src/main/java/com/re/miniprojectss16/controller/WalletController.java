package com.re.miniprojectss16.controller;

import com.re.miniprojectss16.entity.Wallet;
import com.re.miniprojectss16.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
public class WalletController {

    @Autowired
    private WalletService walletService;

    @GetMapping("/")
    public String home(Model model) {
        return "index";
    }

    @PostMapping("/api/wallets")
    public ResponseEntity<Wallet> createWallet() {
        Wallet newWallet = new Wallet();
        newWallet.setBalance(BigDecimal.ZERO); // Initial balance
        Wallet savedWallet = walletService.createWallet(newWallet); // Save wallet
        return ResponseEntity.ok(savedWallet); // Return the saved wallet
    }

    @PostMapping("/api/wallets/transfer")
    public ResponseEntity<String> transferMoney(@RequestParam Long fromWalletId,
                                                @RequestParam Long toWalletId,
                                                @RequestParam BigDecimal amount) {
        try {
            walletService.transferMoney(fromWalletId, toWalletId, amount);
            return ResponseEntity.ok("Transfer successful");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/api/wallets/{id}")
    public String getWallet(@PathVariable Long id, Model model) {
        Wallet wallet = walletService.getWalletById(id);
        model.addAttribute("wallet", wallet);
        return "index"; // Returns the template with wallet info
    }
}