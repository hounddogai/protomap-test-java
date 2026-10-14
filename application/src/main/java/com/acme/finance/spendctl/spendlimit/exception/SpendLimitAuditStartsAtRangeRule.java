package com.acme.finance.spendctl.spendlimit.exception;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitAuditStartsAtRangeRule(int min, int max) implements SpendLimitAuditRule {
    @Override
    public List<String> check(SpendLimitAudit item) {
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
