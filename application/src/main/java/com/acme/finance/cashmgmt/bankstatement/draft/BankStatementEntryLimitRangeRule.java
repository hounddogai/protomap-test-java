package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;

public record BankStatementEntryLimitRangeRule(int min, int max) implements BankStatementEntryRule {
    @Override
    public List<String> check(BankStatementEntry item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
