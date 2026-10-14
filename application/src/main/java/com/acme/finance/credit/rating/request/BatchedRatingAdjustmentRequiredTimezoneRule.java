package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public record BatchedRatingAdjustmentRequiredTimezoneRule(String message) implements BatchedRatingAdjustmentRule {
    @Override
    public List<String> check(BatchedRatingAdjustment item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
