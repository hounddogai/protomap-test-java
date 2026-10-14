package com.acme.finance.taxops.nexus.digest;

import java.util.ArrayList;
import java.util.List;

public record NexusEstimateRequiredReviewerRule(String message) implements NexusEstimateRule {
    @Override
    public List<String> check(NexusEstimate item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
