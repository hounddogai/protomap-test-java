package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;

public record RollingLimitBreachMilestoneSummaryLengthRule(int maxLength) implements RollingLimitBreachMilestoneRule {
    @Override
    public List<String> check(RollingLimitBreachMilestone item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
