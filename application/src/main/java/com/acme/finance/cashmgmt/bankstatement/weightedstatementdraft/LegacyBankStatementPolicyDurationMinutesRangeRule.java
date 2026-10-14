package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public record LegacyBankStatementPolicyDurationMinutesRangeRule(
        int min,
        int max) implements LegacyBankStatementPolicyRule {
    @Override
    public List<String> check(LegacyBankStatementPolicy item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
