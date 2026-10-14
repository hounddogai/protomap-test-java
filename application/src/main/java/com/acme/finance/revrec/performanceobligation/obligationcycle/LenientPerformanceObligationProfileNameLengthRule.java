package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;

public record LenientPerformanceObligationProfileNameLengthRule(
        int maxLength) implements LenientPerformanceObligationProfileRule {
    @Override
    public List<String> check(LenientPerformanceObligationProfile item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
