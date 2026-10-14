package com.acme.finance.credit.limitbreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record PendingLimitBreachDigestCapacityRangeRule(int min, int max) implements PendingLimitBreachDigestRule {
    @Override
    public List<String> check(PendingLimitBreachDigest item) {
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
