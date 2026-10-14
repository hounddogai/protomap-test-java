package com.acme.finance.investor.capitalcall.manifest;

public record CapitalCallTargetLimitOffsetAdjuster(double weight) implements CapitalCallTargetFactor {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(CapitalCallTarget item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
