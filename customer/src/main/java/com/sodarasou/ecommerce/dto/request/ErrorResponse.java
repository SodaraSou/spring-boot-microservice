package com.sodarasou.ecommerce.dto.request;

import java.util.Map;

public record ErrorResponse(
        Map<String, String> errors
) {
}
