package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementOverrideNameLengthRule(int maxLength) implements FallbackBankStatementOverrideRule {
    @Override
    public List<String> check(FallbackBankStatementOverride item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
