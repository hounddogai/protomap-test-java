package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public record ManualPoolScoreRequiredLedgerCodeRule(String message) implements ManualPoolScoreRule {
    @Override
    public List<String> check(ManualPoolScore item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
