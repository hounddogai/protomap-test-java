package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;

public record RatingAssignmentRequiredCodeRule(String message) implements RatingAssignmentRule {
    @Override
    public List<String> check(RatingAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
