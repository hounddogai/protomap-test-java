package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedAmortizationReservationAdjuster(double step) implements CappedAmortizationReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedAmortizationReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
