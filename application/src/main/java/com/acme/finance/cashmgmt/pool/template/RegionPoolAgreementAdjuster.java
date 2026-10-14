package com.acme.finance.cashmgmt.pool.template;

import java.util.Map;

public record RegionPoolAgreementAdjuster(Map<String, Double> factors) implements PoolAgreementStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PoolAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
