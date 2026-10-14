package com.acme.finance.taxops.provision.reservation;

import java.util.List;

public record TieredProvisionReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ProvisionReservationStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ProvisionReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
