package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public record BankStatementPreferenceRequiredLabelRule(String message) implements BankStatementPreferenceRule {
    @Override
    public List<String> check(BankStatementPreference item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
