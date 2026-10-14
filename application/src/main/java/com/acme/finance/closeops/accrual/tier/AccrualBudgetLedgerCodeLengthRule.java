package com.acme.finance.closeops.accrual.tier;

import java.util.ArrayList;
import java.util.List;

public record AccrualBudgetLedgerCodeLengthRule(int maxLength) implements AccrualBudgetRule {
    @Override
    public List<String> check(AccrualBudget item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
