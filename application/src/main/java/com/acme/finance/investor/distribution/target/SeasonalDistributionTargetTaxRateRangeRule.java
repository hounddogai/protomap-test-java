package com.acme.finance.investor.distribution.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalDistributionTargetTaxRateRangeRule(
        double min,
        double max) implements SeasonalDistributionTargetRule {
    @Override
    public List<String> check(SeasonalDistributionTarget item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
