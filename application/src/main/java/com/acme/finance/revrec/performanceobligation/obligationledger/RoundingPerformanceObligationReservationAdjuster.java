package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationReservationAdjuster(
        double step) implements PerformanceObligationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
