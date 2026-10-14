package com.acme.finance.closeops.consolidation.reservation;

import java.util.Map;

public record LabelScheduledConsolidationReservationAdjuster(
        Map<String, Double> factors) implements ScheduledConsolidationReservationModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScheduledConsolidationReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
