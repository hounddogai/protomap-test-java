package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationReservationCostCenterLengthRule(
        int maxLength) implements ScheduledConsolidationReservationRule {
    @Override
    public List<String> check(ScheduledConsolidationReservation item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
