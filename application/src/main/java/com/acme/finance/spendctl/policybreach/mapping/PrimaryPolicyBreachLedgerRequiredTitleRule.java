package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPolicyBreachLedgerRequiredTitleRule(String message) implements PrimaryPolicyBreachLedgerRule {
    @Override
    public List<String> check(PrimaryPolicyBreachLedger item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
