package com.acme.finance.spendctl.receipt.plan;

import java.util.List;

public record TieredGlobalReceiptReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalReceiptReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalReceiptReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
