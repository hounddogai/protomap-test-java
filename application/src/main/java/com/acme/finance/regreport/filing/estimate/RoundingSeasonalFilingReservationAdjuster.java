package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalFilingReservationAdjuster(double step) implements SeasonalFilingReservationFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalFilingReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
