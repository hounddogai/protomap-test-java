package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.Map;

public record TitleLegacyAmortizationRecordAdjuster(
        Map<String, Double> factors) implements LegacyAmortizationRecordAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LegacyAmortizationRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
