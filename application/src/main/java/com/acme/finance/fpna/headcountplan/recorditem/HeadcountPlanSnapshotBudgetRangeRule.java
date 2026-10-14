package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanSnapshotBudgetRangeRule(double min, double max) implements HeadcountPlanSnapshotRule {
    @Override
    public List<String> check(HeadcountPlanSnapshot item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
