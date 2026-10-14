package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingMappingUpdatedAtRangeRule(int min, int max) implements AdaptiveRatingMappingRule {
    @Override
    public List<String> check(AdaptiveRatingMapping item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
