package com.acme.finance.investor.fund.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedFundReservationAdjuster(double step) implements WeightedFundReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedFundReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
