package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingAssignmentLabelLengthRule(int maxLength) implements AdaptiveRatingAssignmentRule {
    @Override
    public List<String> check(AdaptiveRatingAssignment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
