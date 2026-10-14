package com.acme.finance.revrec.deferral.reservation;

import java.util.Map;

public record TitleDeferralReservationAdjuster(Map<String, Double> factors) implements DeferralReservationStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DeferralReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
