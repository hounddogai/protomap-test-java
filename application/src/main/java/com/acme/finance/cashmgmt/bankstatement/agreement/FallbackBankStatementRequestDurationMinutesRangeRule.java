package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementRequestDurationMinutesRangeRule(
        int min,
        int max) implements FallbackBankStatementRequestRule {
    @Override
    public List<String> check(FallbackBankStatementRequest item) {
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
