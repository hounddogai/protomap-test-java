package com.acme.finance.leasing.amortization.reservation;

public record MinimumWeightedAmortizationReservationAdjuster(
        double minimum) implements WeightedAmortizationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedAmortizationReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
