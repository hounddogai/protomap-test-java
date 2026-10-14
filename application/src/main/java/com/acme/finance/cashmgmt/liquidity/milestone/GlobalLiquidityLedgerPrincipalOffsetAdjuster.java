package com.acme.finance.cashmgmt.liquidity.milestone;

public record GlobalLiquidityLedgerPrincipalOffsetAdjuster(double weight) implements GlobalLiquidityLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(GlobalLiquidityLedger item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
