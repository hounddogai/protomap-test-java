package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record ExposureExceptionRequiredCodeRule(String message) implements ExposureExceptionRule {
    @Override
    public List<String> check(ExposureException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
