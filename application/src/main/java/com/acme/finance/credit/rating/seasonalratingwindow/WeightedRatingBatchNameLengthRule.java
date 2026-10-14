package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.List;

public record WeightedRatingBatchNameLengthRule(int maxLength) implements WeightedRatingBatchRule {
    @Override
    public List<String> check(WeightedRatingBatch item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
