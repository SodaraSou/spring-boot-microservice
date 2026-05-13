package com.sodarasou.ecommerce.dto.response;

import com.sodarasou.ecommerce.entity.Address;

public record CustomerResponse(
        String id,
        String firstName,
        String lastName,
        String email,
        Address address) {
}
