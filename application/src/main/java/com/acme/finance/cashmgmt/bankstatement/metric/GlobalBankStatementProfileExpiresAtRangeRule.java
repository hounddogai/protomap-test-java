package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.ArrayList;
import java.util.List;

public record GlobalBankStatementProfileExpiresAtRangeRule(int min, int max) implements GlobalBankStatementProfileRule {
    @Override
    public List<String> check(GlobalBankStatementProfile item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
