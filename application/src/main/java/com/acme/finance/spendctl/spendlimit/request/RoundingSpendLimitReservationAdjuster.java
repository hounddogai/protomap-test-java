package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitReservationAdjuster(double step) implements SpendLimitReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
