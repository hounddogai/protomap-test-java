package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPerformanceObligationBundleRequiredCodeRule(
        String message) implements SeasonalPerformanceObligationBundleRule {
    @Override
    public List<String> check(SeasonalPerformanceObligationBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
