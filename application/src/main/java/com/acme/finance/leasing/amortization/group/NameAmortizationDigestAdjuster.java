package com.acme.finance.leasing.amortization.group;

import java.util.Map;

public record NameAmortizationDigestAdjuster(Map<String, Double> factors) implements AmortizationDigestStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AmortizationDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
