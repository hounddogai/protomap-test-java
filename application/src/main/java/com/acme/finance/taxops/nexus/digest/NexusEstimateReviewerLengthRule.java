package com.acme.finance.taxops.nexus.digest;

import java.util.ArrayList;
import java.util.List;

public record NexusEstimateReviewerLengthRule(int maxLength) implements NexusEstimateRule {
    @Override
    public List<String> check(NexusEstimate item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
