package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPerformanceObligationBundleRequiredTitleRule(
        String message) implements SeasonalPerformanceObligationBundleRule {
    @Override
    public List<String> check(SeasonalPerformanceObligationBundle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
