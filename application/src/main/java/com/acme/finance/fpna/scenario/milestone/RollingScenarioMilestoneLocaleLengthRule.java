package com.acme.finance.fpna.scenario.milestone;

import java.util.ArrayList;
import java.util.List;

public record RollingScenarioMilestoneLocaleLengthRule(int maxLength) implements RollingScenarioMilestoneRule {
    @Override
    public List<String> check(RollingScenarioMilestone item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
