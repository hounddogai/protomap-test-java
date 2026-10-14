package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationSegmentAllowedReviewerRule(
        List<String> allowed) implements PerformanceObligationSegmentRule {
    @Override
    public List<String> check(PerformanceObligationSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is stale", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
