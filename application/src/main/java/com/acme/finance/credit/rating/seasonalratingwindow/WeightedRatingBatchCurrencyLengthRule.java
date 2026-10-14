package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.List;

public record WeightedRatingBatchCurrencyLengthRule(int maxLength) implements WeightedRatingBatchRule {
    @Override
    public List<String> check(WeightedRatingBatch item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
