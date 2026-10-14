package com.acme.finance.cashmgmt.liquidity.milestone;

public record CapGlobalLiquidityLedgerAdjuster(double cap) implements GlobalLiquidityLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalLiquidityLedger item, double value) {
        return Math.min(value, cap);
    }
}
