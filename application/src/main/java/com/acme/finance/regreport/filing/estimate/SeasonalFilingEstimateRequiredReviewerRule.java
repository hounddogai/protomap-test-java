package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public record SeasonalFilingEstimateRequiredReviewerRule(String message) implements SeasonalFilingEstimateRule {
    @Override
    public List<String> check(SeasonalFilingEstimate item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
