package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachAuditSequenceRangeRule(int min, int max) implements LimitBreachAuditRule {
    @Override
    public List<String> check(LimitBreachAudit item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
