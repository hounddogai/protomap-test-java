package com.acme.finance.credit.covenant.plan;

import java.util.ArrayList;
import java.util.List;

public record StrictCovenantPlanLedgerCodeLengthRule(int maxLength) implements StrictCovenantPlanRule {
    @Override
    public List<String> check(StrictCovenantPlan item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
