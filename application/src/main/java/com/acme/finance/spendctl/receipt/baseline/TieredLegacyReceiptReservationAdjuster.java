package com.acme.finance.spendctl.receipt.baseline;

import java.util.List;

public record TieredLegacyReceiptReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyReceiptReservationStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyReceiptReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
