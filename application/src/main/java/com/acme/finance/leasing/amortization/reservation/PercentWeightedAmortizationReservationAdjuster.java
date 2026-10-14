package com.acme.finance.leasing.amortization.reservation;

public record PercentWeightedAmortizationReservationAdjuster(
        double percent) implements WeightedAmortizationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedAmortizationReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
