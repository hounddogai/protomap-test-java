package com.acme.finance.regreport.statutoryreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnSnapshotBudgetRangeRule(double min, double max) implements StatutoryReturnSnapshotRule {
    @Override
    public List<String> check(StatutoryReturnSnapshot item) {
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
