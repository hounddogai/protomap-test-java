package com.acme.finance.closeops.accrual.summary;

public record PercentAccrualReservationAdjuster(double percent) implements AccrualReservationFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
