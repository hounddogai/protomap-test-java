package com.acme.finance.investor.nav.digest;

import java.util.Map;

public record LabelRollingNavDigestAdjuster(Map<String, Double> factors) implements RollingNavDigestModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RollingNavDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
