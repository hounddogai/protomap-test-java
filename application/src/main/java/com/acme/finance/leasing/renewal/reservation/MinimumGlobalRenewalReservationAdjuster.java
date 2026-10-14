package com.acme.finance.leasing.renewal.reservation;

public record MinimumGlobalRenewalReservationAdjuster(double minimum) implements GlobalRenewalReservationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalRenewalReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
