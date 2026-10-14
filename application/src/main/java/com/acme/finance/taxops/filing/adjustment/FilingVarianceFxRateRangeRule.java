package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.List;

public record FilingVarianceFxRateRangeRule(double min, double max) implements FilingVarianceRule {
    @Override
    public List<String> check(FilingVariance item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
