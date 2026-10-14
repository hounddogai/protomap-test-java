package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingPlanRevisionRangeRule(int min, int max) implements RatingPlanRule {
    @Override
    public List<String> check(RatingPlan item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
