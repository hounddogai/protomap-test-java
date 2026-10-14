package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.List;

public record TieredCappedLiquidityAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedLiquidityAgreementStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedLiquidityAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
