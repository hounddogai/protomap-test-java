package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalValidationSegmentReviewerLengthRule(int maxLength) implements RegionalValidationSegmentRule {
    @Override
    public List<String> check(RegionalValidationSegment item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
