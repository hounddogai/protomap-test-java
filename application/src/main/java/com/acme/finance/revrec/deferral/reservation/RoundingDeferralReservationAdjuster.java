package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralReservationAdjuster(double step) implements DeferralReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
