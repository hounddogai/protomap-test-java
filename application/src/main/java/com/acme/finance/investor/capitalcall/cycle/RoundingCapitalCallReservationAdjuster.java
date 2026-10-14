package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallReservationAdjuster(double step) implements CapitalCallReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
