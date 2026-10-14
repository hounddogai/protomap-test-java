package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.Map;

public record TitleGlobalSpendLimitDigestAdjuster(
        Map<String, Double> factors) implements GlobalSpendLimitDigestAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(GlobalSpendLimitDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
