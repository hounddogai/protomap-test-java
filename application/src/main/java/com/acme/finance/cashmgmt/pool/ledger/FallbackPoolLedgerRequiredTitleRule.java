package com.acme.finance.cashmgmt.pool.ledger;

import java.util.ArrayList;
import java.util.List;

public record FallbackPoolLedgerRequiredTitleRule(String message) implements FallbackPoolLedgerRule {
    @Override
    public List<String> check(FallbackPoolLedger item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
