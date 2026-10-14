package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.ArrayList;
import java.util.List;

public record BankStatementRollupRequiredCodeRule(String message) implements BankStatementRollupRule {
    @Override
    public List<String> check(BankStatementRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
