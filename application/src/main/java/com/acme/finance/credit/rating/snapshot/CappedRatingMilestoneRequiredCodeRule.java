package com.acme.finance.credit.rating.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CappedRatingMilestoneRequiredCodeRule(String message) implements CappedRatingMilestoneRule {
    @Override
    public List<String> check(CappedRatingMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
