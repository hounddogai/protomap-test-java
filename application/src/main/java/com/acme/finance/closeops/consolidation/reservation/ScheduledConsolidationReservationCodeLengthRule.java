package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationReservationCodeLengthRule(
        int maxLength) implements ScheduledConsolidationReservationRule {
    @Override
    public List<String> check(ScheduledConsolidationReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
