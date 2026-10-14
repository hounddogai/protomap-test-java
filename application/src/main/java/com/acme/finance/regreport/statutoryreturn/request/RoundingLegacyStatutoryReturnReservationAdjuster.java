package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyStatutoryReturnReservationAdjuster(
        double step) implements LegacyStatutoryReturnReservationFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyStatutoryReturnReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
