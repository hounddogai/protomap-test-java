package com.acme.finance.taxops.filing.filingadjustment;

import java.util.Map;

public record CategoryRegionalFilingBaselineAdjuster(
        Map<String, Double> factors) implements RegionalFilingBaselineAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(RegionalFilingBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
