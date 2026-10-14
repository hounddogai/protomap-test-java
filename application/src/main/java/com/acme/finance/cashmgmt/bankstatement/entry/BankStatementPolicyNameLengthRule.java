package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public record BankStatementPolicyNameLengthRule(int maxLength) implements BankStatementPolicyRule {
    @Override
    public List<String> check(BankStatementPolicy item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
