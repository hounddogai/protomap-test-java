package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementOverrideCodeLengthRule(int maxLength) implements FallbackBankStatementOverrideRule {
    @Override
    public List<String> check(FallbackBankStatementOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
