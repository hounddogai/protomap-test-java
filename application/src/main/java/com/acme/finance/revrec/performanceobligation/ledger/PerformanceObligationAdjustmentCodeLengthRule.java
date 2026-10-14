package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAdjustmentCodeLengthRule(
        int maxLength) implements PerformanceObligationAdjustmentRule {
    @Override
    public List<String> check(PerformanceObligationAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
