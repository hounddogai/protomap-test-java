package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record BankStatementOverrideRequiredCodeRule(String message) implements BankStatementOverrideRule {
    @Override
    public List<String> check(BankStatementOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
