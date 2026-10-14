package com.acme.finance.regreport.validation.proposal;

public record ValidationEntryCostOffsetAdjuster(double weight) implements ValidationEntryFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(ValidationEntry item, double value) {
        return value + item.getCost() * weight;
    }
}
