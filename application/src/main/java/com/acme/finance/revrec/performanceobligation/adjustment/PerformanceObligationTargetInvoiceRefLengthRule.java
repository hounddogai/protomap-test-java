package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationTargetInvoiceRefLengthRule(
        int maxLength) implements PerformanceObligationTargetRule {
    @Override
    public List<String> check(PerformanceObligationTarget item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
