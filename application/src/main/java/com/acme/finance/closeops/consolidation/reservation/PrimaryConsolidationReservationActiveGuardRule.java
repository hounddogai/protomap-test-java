package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationReservationActiveGuardRule(
        double limit) implements PrimaryConsolidationReservationRule {
    @Override
    public List<String> check(PrimaryConsolidationReservation item) {
        if (item.isActive() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while active", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
