package com.acme.finance.credit.covenant.plan;

import java.util.ArrayList;
import java.util.List;

public record CovenantSnapshotDiscountRangeRule(double min, double max) implements CovenantSnapshotRule {
    @Override
    public List<String> check(CovenantSnapshot item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
