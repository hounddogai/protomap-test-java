package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRatingPlanCodeLengthRule(int maxLength) implements PrimaryRatingPlanRule {
    @Override
    public List<String> check(PrimaryRatingPlan item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
