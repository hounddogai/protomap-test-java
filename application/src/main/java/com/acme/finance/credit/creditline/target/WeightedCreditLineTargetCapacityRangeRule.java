package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineTargetCapacityRangeRule(int min, int max) implements WeightedCreditLineTargetRule {
    @Override
    public List<String> check(WeightedCreditLineTarget item) {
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
