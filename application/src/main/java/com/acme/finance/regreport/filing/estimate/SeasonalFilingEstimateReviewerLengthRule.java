package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public record SeasonalFilingEstimateReviewerLengthRule(int maxLength) implements SeasonalFilingEstimateRule {
    @Override
    public List<String> check(SeasonalFilingEstimate item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
