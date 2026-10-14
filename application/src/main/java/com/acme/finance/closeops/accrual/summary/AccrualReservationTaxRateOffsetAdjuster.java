package com.acme.finance.closeops.accrual.summary;

public record AccrualReservationTaxRateOffsetAdjuster(double weight) implements AccrualReservationFactor {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(AccrualReservation item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
