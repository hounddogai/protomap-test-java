package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackAmortizationMappingLabelLengthRule(int maxLength) implements FallbackAmortizationMappingRule {
    @Override
    public List<String> check(FallbackAmortizationMapping item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
