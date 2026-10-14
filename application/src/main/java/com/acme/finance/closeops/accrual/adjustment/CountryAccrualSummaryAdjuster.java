package com.acme.finance.closeops.accrual.adjustment;

import java.util.Map;

public record CountryAccrualSummaryAdjuster(Map<String, Double> factors) implements AccrualSummaryAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(AccrualSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
