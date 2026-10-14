package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationReservationFloorValueRangeRule(
        double min,
        double max) implements PrimaryConsolidationReservationRule {
    @Override
    public List<String> check(PrimaryConsolidationReservation item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
