package com.acme.finance.closeops.accrual.tier;

import java.util.ArrayList;
import java.util.List;

public record AccrualBudgetRequiredLedgerCodeRule(String message) implements AccrualBudgetRule {
    @Override
    public List<String> check(AccrualBudget item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
