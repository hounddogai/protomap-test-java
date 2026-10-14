package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedLiquidityDigestAdjuster(double step) implements CappedLiquidityDigestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedLiquidityDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
