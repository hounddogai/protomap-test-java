package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public record LenientPerformanceObligationLedgerLabelLengthRule(
        int maxLength) implements LenientPerformanceObligationLedgerRule {
    @Override
    public List<String> check(LenientPerformanceObligationLedger item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
