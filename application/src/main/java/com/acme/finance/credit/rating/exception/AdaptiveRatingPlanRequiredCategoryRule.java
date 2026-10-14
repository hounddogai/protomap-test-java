package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingPlanRequiredCategoryRule(String message) implements AdaptiveRatingPlanRule {
    @Override
    public List<String> check(AdaptiveRatingPlan item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
