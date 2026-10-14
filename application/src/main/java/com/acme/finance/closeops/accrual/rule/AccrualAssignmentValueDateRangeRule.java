package com.acme.finance.closeops.accrual.rule;

import java.util.ArrayList;
import java.util.List;

public record AccrualAssignmentValueDateRangeRule(int min, int max) implements AccrualAssignmentRule {
    @Override
    public List<String> check(AccrualAssignment item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
