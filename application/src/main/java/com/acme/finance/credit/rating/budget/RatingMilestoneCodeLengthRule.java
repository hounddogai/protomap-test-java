package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public record RatingMilestoneCodeLengthRule(int maxLength) implements RatingMilestoneRule {
    @Override
    public List<String> check(RatingMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
