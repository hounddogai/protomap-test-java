package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledConsolidationReservationAdjuster(
        double step) implements ScheduledConsolidationReservationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledConsolidationReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
