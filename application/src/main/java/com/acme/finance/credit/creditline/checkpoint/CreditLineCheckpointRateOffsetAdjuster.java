package com.acme.finance.credit.creditline.checkpoint;

public record CreditLineCheckpointRateOffsetAdjuster(double weight) implements CreditLineCheckpointModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(CreditLineCheckpoint item, double value) {
        return value + item.getRate() * weight;
    }
}
