package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record BankStatementBaselineAttemptsRangeRule(int min, int max) implements BankStatementBaselineRule {
    @Override
    public List<String> check(BankStatementBaseline item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
