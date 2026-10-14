package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record CappedRatingPlanContactEmailLengthRule(int maxLength) implements CappedRatingPlanRule {
    @Override
    public List<String> check(CappedRatingPlan item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
