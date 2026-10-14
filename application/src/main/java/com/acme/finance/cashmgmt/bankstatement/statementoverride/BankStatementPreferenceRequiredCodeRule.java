package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public record BankStatementPreferenceRequiredCodeRule(String message) implements BankStatementPreferenceRule {
    @Override
    public List<String> check(BankStatementPreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
