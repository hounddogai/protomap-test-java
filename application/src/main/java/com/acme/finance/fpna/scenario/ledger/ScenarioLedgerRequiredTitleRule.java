package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public record ScenarioLedgerRequiredTitleRule(String message) implements ScenarioLedgerRule {
    @Override
    public List<String> check(ScenarioLedger item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
