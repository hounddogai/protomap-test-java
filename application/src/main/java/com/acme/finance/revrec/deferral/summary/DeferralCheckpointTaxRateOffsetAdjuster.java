package com.acme.finance.revrec.deferral.summary;

public record DeferralCheckpointTaxRateOffsetAdjuster(double weight) implements DeferralCheckpointStep {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(DeferralCheckpoint item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
