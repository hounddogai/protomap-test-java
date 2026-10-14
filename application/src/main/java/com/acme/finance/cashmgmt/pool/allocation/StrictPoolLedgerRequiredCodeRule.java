package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.List;

public record StrictPoolLedgerRequiredCodeRule(String message) implements StrictPoolLedgerRule {
    @Override
    public List<String> check(StrictPoolLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
