package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationLedgerRequiredTitleRule(
        String message) implements GlobalPerformanceObligationLedgerRule {
    @Override
    public List<String> check(GlobalPerformanceObligationLedger item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
