package com.acme.finance.cashmgmt.liquidity.milestone;

public record MinimumGlobalLiquidityLedgerAdjuster(double minimum) implements GlobalLiquidityLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalLiquidityLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
