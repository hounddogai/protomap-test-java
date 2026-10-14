package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public record BankStatementRuleCodeLengthRule(int maxLength) implements BankStatementRuleRule {
    @Override
    public List<String> check(BankStatementRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
