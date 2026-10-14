package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public record NexusReviewRequiredSegmentRule(String message) implements NexusReviewRule {
    @Override
    public List<String> check(NexusReview item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
