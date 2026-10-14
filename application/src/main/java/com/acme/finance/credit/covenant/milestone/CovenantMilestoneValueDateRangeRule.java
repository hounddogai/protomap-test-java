package com.acme.finance.credit.covenant.milestone;

import java.util.ArrayList;
import java.util.List;

public record CovenantMilestoneValueDateRangeRule(int min, int max) implements CovenantMilestoneRule {
    @Override
    public List<String> check(CovenantMilestone item) {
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
