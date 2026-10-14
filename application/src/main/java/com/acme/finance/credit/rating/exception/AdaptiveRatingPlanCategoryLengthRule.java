package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingPlanCategoryLengthRule(int maxLength) implements AdaptiveRatingPlanRule {
    @Override
    public List<String> check(AdaptiveRatingPlan item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
