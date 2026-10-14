package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxLotReservationRequiredCodeRule(String message) implements ScheduledTaxLotReservationRule {
    @Override
    public List<String> check(ScheduledTaxLotReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
