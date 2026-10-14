package com.acme.finance.cashmgmt.liquidity.group;

import java.util.List;

public record TieredCappedLiquidityDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedLiquidityDigestModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedLiquidityDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
