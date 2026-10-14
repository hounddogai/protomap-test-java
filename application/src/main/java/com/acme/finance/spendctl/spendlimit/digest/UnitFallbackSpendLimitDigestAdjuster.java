package com.acme.finance.spendctl.spendlimit.digest;

import java.util.Map;

public record UnitFallbackSpendLimitDigestAdjuster(
        Map<String, Double> factors) implements FallbackSpendLimitDigestStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(FallbackSpendLimitDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
