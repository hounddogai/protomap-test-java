package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public record TaxLotPlanCreatedAtRangeRule(int min, int max) implements TaxLotPlanRule {
    @Override
    public List<String> check(TaxLotPlan item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
