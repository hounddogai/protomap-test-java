package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public record BankStatementPolicyRequiredNameRule(String message) implements BankStatementPolicyRule {
    @Override
    public List<String> check(BankStatementPolicy item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
