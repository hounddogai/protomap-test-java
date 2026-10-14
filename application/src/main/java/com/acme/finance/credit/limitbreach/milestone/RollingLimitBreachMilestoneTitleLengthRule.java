package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;

public record RollingLimitBreachMilestoneTitleLengthRule(int maxLength) implements RollingLimitBreachMilestoneRule {
    @Override
    public List<String> check(RollingLimitBreachMilestone item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
