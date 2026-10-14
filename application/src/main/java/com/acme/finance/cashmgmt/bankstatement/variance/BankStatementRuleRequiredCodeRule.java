package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public record BankStatementRuleRequiredCodeRule(String message) implements BankStatementRuleRule {
    @Override
    public List<String> check(BankStatementRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
