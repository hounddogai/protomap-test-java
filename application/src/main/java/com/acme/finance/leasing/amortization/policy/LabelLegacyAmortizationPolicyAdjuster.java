package com.acme.finance.leasing.amortization.policy;

import java.util.Map;

public record LabelLegacyAmortizationPolicyAdjuster(
        Map<String, Double> factors) implements LegacyAmortizationPolicyFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LegacyAmortizationPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
