package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RatingAdjustmentRequiredDescriptionRule(String message) implements RatingAdjustmentRule {
    @Override
    public List<String> check(RatingAdjustment item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
