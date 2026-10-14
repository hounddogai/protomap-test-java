package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureReservationAdjuster(double step) implements ExposureReservationFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
