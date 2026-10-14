package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationReservationRequiredChannelRule(String message) implements ReconciliationReservationRule {
    @Override
    public List<String> check(ReconciliationReservation item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
