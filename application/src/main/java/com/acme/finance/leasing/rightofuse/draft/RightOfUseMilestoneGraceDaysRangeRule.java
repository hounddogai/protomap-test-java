package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseMilestoneGraceDaysRangeRule(int min, int max) implements RightOfUseMilestoneRule {
    @Override
    public List<String> check(RightOfUseMilestone item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
