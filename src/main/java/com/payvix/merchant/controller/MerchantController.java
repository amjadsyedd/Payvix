package com.payvix.merchant.controller;

import com.payvix.merchant.dto.response.MerchantResponse;
import com.payvix.merchant.service.MerchantService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/merchants")
@RequiredArgsConstructor

//Getting ALl Merchants and by ID
public class MerchantController {

    private final MerchantService merchantService;

    @GetMapping
    public ResponseEntity<List<MerchantResponse>> getAllMerchants() {

        return ResponseEntity.ok(
                merchantService.getAllMerchants()
        );
    }

    @GetMapping("/{merchantId}")
    public ResponseEntity<MerchantResponse> getMerchantById(
            @PathVariable UUID merchantId) {

        return ResponseEntity.ok(
                merchantService.getMerchantById(merchantId)
        );
    }
}