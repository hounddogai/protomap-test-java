package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;

public record LenientPerformanceObligationProfileRequiredEntityCodeRule(
        String message) implements LenientPerformanceObligationProfileRule {
    @Override
    public List<String> check(LenientPerformanceObligationProfile item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
