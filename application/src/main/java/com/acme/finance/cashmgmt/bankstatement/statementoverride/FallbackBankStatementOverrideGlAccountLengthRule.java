package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementOverrideGlAccountLengthRule(
        int maxLength) implements FallbackBankStatementOverrideRule {
    @Override
    public List<String> check(FallbackBankStatementOverride item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
