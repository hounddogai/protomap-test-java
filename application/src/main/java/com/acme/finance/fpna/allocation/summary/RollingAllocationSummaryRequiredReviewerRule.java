package com.acme.finance.fpna.allocation.summary;

import java.util.ArrayList;
import java.util.List;

public record RollingAllocationSummaryRequiredReviewerRule(String message) implements RollingAllocationSummaryRule {
    @Override
    public List<String> check(RollingAllocationSummary item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
