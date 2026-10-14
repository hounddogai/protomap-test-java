package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionReviewScoreRangeRule(double min, double max) implements PlanVersionReviewRule {
    @Override
    public List<String> check(PlanVersionReview item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
