package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingReservationAdjuster(double step) implements FilingReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
