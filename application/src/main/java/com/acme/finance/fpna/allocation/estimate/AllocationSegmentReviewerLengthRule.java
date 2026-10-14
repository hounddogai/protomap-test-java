package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationSegmentReviewerLengthRule(int maxLength) implements AllocationSegmentRule {
    @Override
    public List<String> check(AllocationSegment item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
