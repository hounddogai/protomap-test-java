package com.acme.finance.closeops.accrual.digest;

import java.util.Map;

public record RegionLenientAccrualDigestAdjuster(Map<String, Double> factors) implements LenientAccrualDigestStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(LenientAccrualDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
