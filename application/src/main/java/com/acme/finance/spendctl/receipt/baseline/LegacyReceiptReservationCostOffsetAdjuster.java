package com.acme.finance.spendctl.receipt.baseline;

public record LegacyReceiptReservationCostOffsetAdjuster(double weight) implements LegacyReceiptReservationStep {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(LegacyReceiptReservation item, double value) {
        return value + item.getCost() * weight;
    }
}
