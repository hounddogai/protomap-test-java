package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingAssignmentRequiredLabelRule(String message) implements AdaptiveRatingAssignmentRule {
    @Override
    public List<String> check(AdaptiveRatingAssignment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
