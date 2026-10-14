package com.acme.finance.investor.capitalcall.agreement;

public record ManualCapitalCallMappingBatchSizeOffsetAdjuster(
        double weight) implements ManualCapitalCallMappingModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(ManualCapitalCallMapping item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
