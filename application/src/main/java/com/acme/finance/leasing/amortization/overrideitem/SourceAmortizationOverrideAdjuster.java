package com.acme.finance.leasing.amortization.overrideitem;

import java.util.Map;

public record SourceAmortizationOverrideAdjuster(Map<String, Double> factors) implements AmortizationOverrideAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(AmortizationOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
