package com.payvix.merchant.service;

import com.payvix.merchant.dto.response.MerchantResponse;

import java.util.List;
import java.util.UUID;

public interface MerchantService {

    List<MerchantResponse> getAllMerchants();

    MerchantResponse getMerchantById(UUID merchantId);
}