package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.ArrayList;
import java.util.List;

public record ForecastDigestTaxRateRangeRule(double min, double max) implements ForecastDigestRule {
    @Override
    public List<String> check(ForecastDigest item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
