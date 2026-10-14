package com.acme.finance.credit.exposure.reservation;

public record CapExposureReservationAdjuster(double cap) implements ExposureReservationFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureReservation item, double value) {
        return Math.min(value, cap);
    }
}
