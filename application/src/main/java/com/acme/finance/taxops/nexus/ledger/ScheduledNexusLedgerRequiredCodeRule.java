package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public record ScheduledNexusLedgerRequiredCodeRule(String message) implements ScheduledNexusLedgerRule {
    @Override
    public List<String> check(ScheduledNexusLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
