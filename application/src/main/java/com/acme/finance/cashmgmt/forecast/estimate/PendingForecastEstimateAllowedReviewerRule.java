package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingForecastEstimateAllowedReviewerRule(List<String> allowed) implements PendingForecastEstimateRule {
    @Override
    public List<String> check(PendingForecastEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is not allowed", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
