package com.acme.finance.regreport.filing.reservation;

import java.util.ArrayList;
import java.util.List;

public record FilingMilestoneQuantityRangeRule(int min, int max) implements FilingMilestoneRule {
    @Override
    public List<String> check(FilingMilestone item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
