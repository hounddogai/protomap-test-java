package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingCycleRequiredTitleRule(String message) implements AdaptiveRatingCycleRule {
    @Override
    public List<String> check(AdaptiveRatingCycle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
