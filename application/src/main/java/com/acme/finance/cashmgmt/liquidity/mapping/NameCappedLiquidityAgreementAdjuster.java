package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.Map;

public record NameCappedLiquidityAgreementAdjuster(
        Map<String, Double> factors) implements CappedLiquidityAgreementStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CappedLiquidityAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
