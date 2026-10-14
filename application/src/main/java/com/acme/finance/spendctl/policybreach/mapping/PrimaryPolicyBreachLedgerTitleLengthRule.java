package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPolicyBreachLedgerTitleLengthRule(int maxLength) implements PrimaryPolicyBreachLedgerRule {
    @Override
    public List<String> check(PrimaryPolicyBreachLedger item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
