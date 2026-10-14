package com.acme.finance.spendctl.spendlimit.target;

import java.util.Map;

public record LocaleSpendLimitDigestAdjuster(Map<String, Double> factors) implements SpendLimitDigestFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(SpendLimitDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
