package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationReservationRequiredCostCenterRule(
        String message) implements ScheduledConsolidationReservationRule {
    @Override
    public List<String> check(ScheduledConsolidationReservation item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
