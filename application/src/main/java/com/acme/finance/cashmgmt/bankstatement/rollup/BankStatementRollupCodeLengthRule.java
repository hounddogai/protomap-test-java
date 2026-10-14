package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.ArrayList;
import java.util.List;

public record BankStatementRollupCodeLengthRule(int maxLength) implements BankStatementRollupRule {
    @Override
    public List<String> check(BankStatementRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
