package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public record WeightedPeriodCloseEstimateTitleLengthRule(int maxLength) implements WeightedPeriodCloseEstimateRule {
    @Override
    public List<String> check(WeightedPeriodCloseEstimate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
