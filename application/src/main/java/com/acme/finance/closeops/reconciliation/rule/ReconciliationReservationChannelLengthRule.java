package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationReservationChannelLengthRule(int maxLength) implements ReconciliationReservationRule {
    @Override
    public List<String> check(ReconciliationReservation item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
