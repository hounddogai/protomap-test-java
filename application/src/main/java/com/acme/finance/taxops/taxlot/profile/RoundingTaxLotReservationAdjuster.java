package com.acme.finance.taxops.taxlot.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotReservationAdjuster(double step) implements TaxLotReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
