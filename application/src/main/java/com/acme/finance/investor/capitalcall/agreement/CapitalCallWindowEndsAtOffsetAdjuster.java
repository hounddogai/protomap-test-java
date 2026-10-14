package com.acme.finance.investor.capitalcall.agreement;

public record CapitalCallWindowEndsAtOffsetAdjuster(double weight) implements CapitalCallWindowAdjuster {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(CapitalCallWindow item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
