package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRatingOverrideRetriesRangeRule(int min, int max) implements PrimaryRatingOverrideRule {
    @Override
    public List<String> check(PrimaryRatingOverride item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
