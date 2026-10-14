package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public record RegionalPoolLedgerRequiredCodeRule(String message) implements RegionalPoolLedgerRule {
    @Override
    public List<String> check(RegionalPoolLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
