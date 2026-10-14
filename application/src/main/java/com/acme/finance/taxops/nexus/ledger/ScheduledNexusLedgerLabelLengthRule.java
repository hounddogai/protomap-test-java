package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public record ScheduledNexusLedgerLabelLengthRule(int maxLength) implements ScheduledNexusLedgerRule {
    @Override
    public List<String> check(ScheduledNexusLedger item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
