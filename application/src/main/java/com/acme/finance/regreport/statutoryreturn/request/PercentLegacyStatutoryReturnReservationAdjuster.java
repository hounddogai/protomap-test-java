package com.acme.finance.regreport.statutoryreturn.request;

public record PercentLegacyStatutoryReturnReservationAdjuster(
        double percent) implements LegacyStatutoryReturnReservationFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyStatutoryReturnReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
