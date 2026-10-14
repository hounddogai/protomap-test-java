package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record CappedRatingPlanLabelLengthRule(int maxLength) implements CappedRatingPlanRule {
    @Override
    public List<String> check(CappedRatingPlan item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
