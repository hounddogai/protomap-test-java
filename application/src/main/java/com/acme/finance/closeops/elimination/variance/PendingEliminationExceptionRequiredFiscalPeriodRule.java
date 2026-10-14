package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record PendingEliminationExceptionRequiredFiscalPeriodRule(
        String message) implements PendingEliminationExceptionRule {
    @Override
    public List<String> check(PendingEliminationException item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
