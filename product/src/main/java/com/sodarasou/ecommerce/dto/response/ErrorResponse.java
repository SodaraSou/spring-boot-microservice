package com.sodarasou.ecommerce.dto.response;

import java.util.Map;

public record ErrorResponse(
        Map<String, String> errors
) {
}
