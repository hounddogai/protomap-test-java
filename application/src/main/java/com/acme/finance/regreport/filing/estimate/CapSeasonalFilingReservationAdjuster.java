package com.acme.finance.regreport.filing.estimate;

public record CapSeasonalFilingReservationAdjuster(double cap) implements SeasonalFilingReservationFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalFilingReservation item, double value) {
        return Math.min(value, cap);
    }
}
