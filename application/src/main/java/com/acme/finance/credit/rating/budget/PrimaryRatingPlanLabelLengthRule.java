package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRatingPlanLabelLengthRule(int maxLength) implements PrimaryRatingPlanRule {
    @Override
    public List<String> check(PrimaryRatingPlan item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
