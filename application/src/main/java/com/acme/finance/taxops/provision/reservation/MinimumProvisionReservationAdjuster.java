package com.acme.finance.taxops.provision.reservation;

public record MinimumProvisionReservationAdjuster(double minimum) implements ProvisionReservationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ProvisionReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
