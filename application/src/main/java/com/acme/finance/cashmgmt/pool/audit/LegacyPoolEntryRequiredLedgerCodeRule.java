package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public record LegacyPoolEntryRequiredLedgerCodeRule(String message) implements LegacyPoolEntryRule {
    @Override
    public List<String> check(LegacyPoolEntry item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
