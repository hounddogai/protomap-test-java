package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record BankStatementOverrideNameLengthRule(int maxLength) implements BankStatementOverrideRule {
    @Override
    public List<String> check(BankStatementOverride item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
