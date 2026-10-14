package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxLotReservationRequiredEntityCodeRule(
        String message) implements ScheduledTaxLotReservationRule {
    @Override
    public List<String> check(ScheduledTaxLotReservation item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
