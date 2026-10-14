package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationBundleCodeLengthRule(int maxLength) implements PerformanceObligationBundleRule {
    @Override
    public List<String> check(PerformanceObligationBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
