package com.acme.finance.taxops.filing.allocation;

public record PercentFilingReservationAdjuster(double percent) implements FilingReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
