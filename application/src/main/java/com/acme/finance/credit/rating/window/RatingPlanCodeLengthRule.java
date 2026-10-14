package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingPlanCodeLengthRule(int maxLength) implements RatingPlanRule {
    @Override
    public List<String> check(RatingPlan item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
