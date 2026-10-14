package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AllocationSegmentAllowedReviewerRule(List<String> allowed) implements AllocationSegmentRule {
    @Override
    public List<String> check(AllocationSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is duplicated", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
