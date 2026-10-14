package com.acme.finance.investor.capitalcall.tier;

public record CapitalCallMappingCapacityOffsetAdjuster(double weight) implements CapitalCallMappingFactor {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(CapitalCallMapping item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
