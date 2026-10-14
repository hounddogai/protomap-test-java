package com.acme.finance.credit.covenant.rollup;

import java.util.Map;

public record LabelCovenantDigestAdjuster(Map<String, Double> factors) implements CovenantDigestStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CovenantDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
