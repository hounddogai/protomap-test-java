package com.acme.finance.investor.fund.proposal;

public record RollingFundWindowQuantityOffsetAdjuster(double weight) implements RollingFundWindowAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(RollingFundWindow item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
