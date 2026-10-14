package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackAmortizationMappingRequiredCodeRule(String message) implements FallbackAmortizationMappingRule {
    @Override
    public List<String> check(FallbackAmortizationMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
