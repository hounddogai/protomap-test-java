package com.acme.finance.taxops.provision.reservation;

public record PercentProvisionReservationAdjuster(double percent) implements ProvisionReservationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ProvisionReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
