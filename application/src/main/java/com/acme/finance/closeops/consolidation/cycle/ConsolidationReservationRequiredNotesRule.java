package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationReservationRequiredNotesRule(String message) implements ConsolidationReservationRule {
    @Override
    public List<String> check(ConsolidationReservation item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
