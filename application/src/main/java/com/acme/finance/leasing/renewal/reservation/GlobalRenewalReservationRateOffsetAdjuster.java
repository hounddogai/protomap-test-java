package com.acme.finance.leasing.renewal.reservation;

public record GlobalRenewalReservationRateOffsetAdjuster(double weight) implements GlobalRenewalReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(GlobalRenewalReservation item, double value) {
        return value + item.getRate() * weight;
    }
}
