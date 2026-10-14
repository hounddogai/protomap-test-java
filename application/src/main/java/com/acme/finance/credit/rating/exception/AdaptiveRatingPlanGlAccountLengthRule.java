package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingPlanGlAccountLengthRule(int maxLength) implements AdaptiveRatingPlanRule {
    @Override
    public List<String> check(AdaptiveRatingPlan item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
