package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public record RatingMilestoneVersionRangeRule(int min, int max) implements RatingMilestoneRule {
    @Override
    public List<String> check(RatingMilestone item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
