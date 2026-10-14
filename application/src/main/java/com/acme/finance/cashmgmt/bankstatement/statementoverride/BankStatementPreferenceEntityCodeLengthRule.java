package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public record BankStatementPreferenceEntityCodeLengthRule(int maxLength) implements BankStatementPreferenceRule {
    @Override
    public List<String> check(BankStatementPreference item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
