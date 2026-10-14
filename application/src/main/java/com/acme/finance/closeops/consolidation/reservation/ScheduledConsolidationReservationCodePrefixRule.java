package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledConsolidationReservationCodePrefixRule(
        String prefix) implements ScheduledConsolidationReservationRule {
    @Override
    public List<String> check(ScheduledConsolidationReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
