package com.acme.finance.taxops.provision.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingProvisionReservationAdjuster(double step) implements ProvisionReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ProvisionReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
