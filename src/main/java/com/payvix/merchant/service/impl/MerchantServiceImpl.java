package com.payvix.merchant.service.impl;

import com.payvix.common.exception.ResourceNotFoundException;
import com.payvix.merchant.dto.response.MerchantResponse;
import com.payvix.merchant.entity.Merchant;
import com.payvix.merchant.repository.MerchantRepository;
import com.payvix.merchant.service.MerchantService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MerchantServiceImpl implements MerchantService {

    private final MerchantRepository merchantRepository;

    @Override
    public List<MerchantResponse> getAllMerchants() {

        return merchantRepository.findAll()
                .stream()
                .map(this::toMerchantResponse)
                .toList();
    }

    @Override
    public MerchantResponse getMerchantById(UUID merchantId) {

        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Merchant", merchantId
                        ));

        return toMerchantResponse(merchant);
    }

    private MerchantResponse toMerchantResponse(Merchant merchant) {

        return new MerchantResponse(
                merchant.getId(),
                merchant.getName(),
                merchant.getEmail(),
                merchant.getBusinessName(),
                merchant.getBusinessType(),
                merchant.getStatus()
        );
    }
}

/*Why are we using toMerchantResponse()?
Both methods need to convert a Merchant entity into a MerchantResponse DTO.

Instead of writing the same conversion logic twice, we created a reusable private method.

This also prevents exposing sensitive merchant information such as GST ID, PAN ID and settlement bank account details.*/