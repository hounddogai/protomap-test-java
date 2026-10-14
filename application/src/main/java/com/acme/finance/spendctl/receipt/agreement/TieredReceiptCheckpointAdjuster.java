package com.acme.finance.spendctl.receipt.agreement;

import java.util.List;

public record TieredReceiptCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ReceiptCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ReceiptCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
