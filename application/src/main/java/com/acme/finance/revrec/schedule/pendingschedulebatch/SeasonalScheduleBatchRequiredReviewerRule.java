package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScheduleBatchRequiredReviewerRule(String message) implements SeasonalScheduleBatchRule {
    @Override
    public List<String> check(SeasonalScheduleBatch item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
