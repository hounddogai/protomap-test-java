package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackAmortizationMappingRequiredLabelRule(String message) implements FallbackAmortizationMappingRule {
    @Override
    public List<String> check(FallbackAmortizationMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
