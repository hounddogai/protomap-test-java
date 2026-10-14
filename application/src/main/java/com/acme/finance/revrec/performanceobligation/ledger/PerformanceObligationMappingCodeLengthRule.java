package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationMappingCodeLengthRule(int maxLength) implements PerformanceObligationMappingRule {
    @Override
    public List<String> check(PerformanceObligationMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
