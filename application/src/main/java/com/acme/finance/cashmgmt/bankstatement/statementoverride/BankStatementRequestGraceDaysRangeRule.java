package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public record BankStatementRequestGraceDaysRangeRule(int min, int max) implements BankStatementRequestRule {
    @Override
    public List<String> check(BankStatementRequest item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
