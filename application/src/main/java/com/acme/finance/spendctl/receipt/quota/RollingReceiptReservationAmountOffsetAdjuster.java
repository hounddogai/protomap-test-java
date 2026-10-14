package com.acme.finance.spendctl.receipt.quota;

public record RollingReceiptReservationAmountOffsetAdjuster(double weight) implements RollingReceiptReservationStep {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(RollingReceiptReservation item, double value) {
        return value + item.getAmount() * weight;
    }
}
