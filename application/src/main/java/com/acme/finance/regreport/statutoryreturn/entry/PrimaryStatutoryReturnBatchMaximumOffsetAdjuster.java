package com.acme.finance.regreport.statutoryreturn.entry;

public record PrimaryStatutoryReturnBatchMaximumOffsetAdjuster(
        double weight) implements PrimaryStatutoryReturnBatchModifier {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(PrimaryStatutoryReturnBatch item, double value) {
        return value + item.getMaximum() * weight;
    }
}
