package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public record ScheduledNexusLedgerRequiredPhoneRule(String message) implements ScheduledNexusLedgerRule {
    @Override
    public List<String> check(ScheduledNexusLedger item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
