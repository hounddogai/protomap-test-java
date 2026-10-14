package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;

public record SeasonalFilingEstimateRateRangeRule(double min, double max) implements SeasonalFilingEstimateRule {
    @Override
    public List<String> check(SeasonalFilingEstimate item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
