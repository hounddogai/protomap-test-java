package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingAssignmentRetriesRangeRule(int min, int max) implements AdaptiveRatingAssignmentRule {
    @Override
    public List<String> check(AdaptiveRatingAssignment item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
