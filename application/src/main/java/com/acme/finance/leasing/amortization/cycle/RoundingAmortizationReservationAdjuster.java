package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAmortizationReservationAdjuster(double step) implements AmortizationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AmortizationReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
