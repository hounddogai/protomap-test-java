package com.acme.finance.spendctl.receipt.plan;

public record GlobalReceiptReservationInterestRateOffsetAdjuster(
        double weight) implements GlobalReceiptReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(GlobalReceiptReservation item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
