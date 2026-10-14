package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;

public record StrictPlanVersionLedgerRequiredTitleRule(String message) implements StrictPlanVersionLedgerRule {
    @Override
    public List<String> check(StrictPlanVersionLedger item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
