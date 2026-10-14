package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityQuotaAdjuster(double step) implements LiquidityQuotaFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
