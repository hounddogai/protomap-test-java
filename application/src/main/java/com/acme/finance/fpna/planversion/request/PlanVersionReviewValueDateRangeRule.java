package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionReviewValueDateRangeRule(int min, int max) implements PlanVersionReviewRule {
    @Override
    public List<String> check(PlanVersionReview item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
