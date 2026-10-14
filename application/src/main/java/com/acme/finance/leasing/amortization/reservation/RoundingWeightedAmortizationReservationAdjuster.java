package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedAmortizationReservationAdjuster(
        double step) implements WeightedAmortizationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedAmortizationReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
