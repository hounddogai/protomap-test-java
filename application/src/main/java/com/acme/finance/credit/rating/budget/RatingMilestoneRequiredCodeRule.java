package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public record RatingMilestoneRequiredCodeRule(String message) implements RatingMilestoneRule {
    @Override
    public List<String> check(RatingMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
