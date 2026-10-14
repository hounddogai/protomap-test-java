package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.Map;

public record NamePrimarySpendLimitQuotaAdjuster(
        Map<String, Double> factors) implements PrimarySpendLimitQuotaAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PrimarySpendLimitQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
