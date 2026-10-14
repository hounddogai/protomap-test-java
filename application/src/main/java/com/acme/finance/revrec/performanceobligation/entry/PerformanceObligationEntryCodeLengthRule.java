package com.acme.finance.revrec.performanceobligation.entry;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationEntryCodeLengthRule(int maxLength) implements PerformanceObligationEntryRule {
    @Override
    public List<String> check(PerformanceObligationEntry item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
