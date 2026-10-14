package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLinePlanCapacityRangeRule(int min, int max) implements WeightedCreditLinePlanRule {
    @Override
    public List<String> check(WeightedCreditLinePlan item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
