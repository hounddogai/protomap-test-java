package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalLiquidityLedgerAdjuster(double step) implements GlobalLiquidityLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalLiquidityLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
