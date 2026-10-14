package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionLedgerRequiredLocaleRule(String message) implements PlanVersionLedgerRule {
    @Override
    public List<String> check(PlanVersionLedger item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
