package com.acme.finance.cashmgmt.liquidity.quota;

public record LiquidityQuotaAmountOffsetAdjuster(double weight) implements LiquidityQuotaFactor {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(LiquidityQuota item, double value) {
        return value + item.getAmount() * weight;
    }
}
