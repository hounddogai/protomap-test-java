package com.acme.finance.leasing.rightofuse.exception;

import java.util.Map;

public record CountryRightOfUseSummaryAdjuster(Map<String, Double> factors) implements RightOfUseSummaryStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(RightOfUseSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
