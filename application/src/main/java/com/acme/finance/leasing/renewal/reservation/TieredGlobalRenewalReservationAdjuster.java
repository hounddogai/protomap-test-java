package com.acme.finance.leasing.renewal.reservation;

import java.util.List;

public record TieredGlobalRenewalReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalRenewalReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalRenewalReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
