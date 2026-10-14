package com.acme.finance.cashmgmt.liquidity.quota;

public record CapLiquidityQuotaAdjuster(double cap) implements LiquidityQuotaFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityQuota item, double value) {
        return Math.min(value, cap);
    }
}
