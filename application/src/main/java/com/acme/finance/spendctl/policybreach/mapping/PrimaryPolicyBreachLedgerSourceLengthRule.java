package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPolicyBreachLedgerSourceLengthRule(int maxLength) implements PrimaryPolicyBreachLedgerRule {
    @Override
    public List<String> check(PrimaryPolicyBreachLedger item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
