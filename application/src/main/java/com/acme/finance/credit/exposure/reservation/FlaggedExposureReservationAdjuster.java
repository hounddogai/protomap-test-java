package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedExposureReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements ExposureReservationFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ExposureReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
