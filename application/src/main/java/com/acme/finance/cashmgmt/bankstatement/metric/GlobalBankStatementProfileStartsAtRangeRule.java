package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.ArrayList;
import java.util.List;

public record GlobalBankStatementProfileStartsAtRangeRule(int min, int max) implements GlobalBankStatementProfileRule {
    @Override
    public List<String> check(GlobalBankStatementProfile item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
