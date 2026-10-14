package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public record BatchedRatingBatchMarginRangeRule(double min, double max) implements BatchedRatingBatchRule {
    @Override
    public List<String> check(BatchedRatingBatch item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
