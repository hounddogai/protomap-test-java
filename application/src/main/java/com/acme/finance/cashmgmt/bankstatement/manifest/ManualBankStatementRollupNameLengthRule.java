package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.ArrayList;
import java.util.List;

public record ManualBankStatementRollupNameLengthRule(int maxLength) implements ManualBankStatementRollupRule {
    @Override
    public List<String> check(ManualBankStatementRollup item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
