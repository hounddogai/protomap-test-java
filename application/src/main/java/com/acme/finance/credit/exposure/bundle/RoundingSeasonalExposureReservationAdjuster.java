package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalExposureReservationAdjuster(double step) implements SeasonalExposureReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalExposureReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
