package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.List;

public record WeightedRatingBatchRequiredNameRule(String message) implements WeightedRatingBatchRule {
    @Override
    public List<String> check(WeightedRatingBatch item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
