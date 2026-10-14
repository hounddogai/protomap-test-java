package com.acme.finance.revrec.deferral.reservation;

import java.util.List;

public record TieredDeferralReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DeferralReservationStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DeferralReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
