package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record AllocationReviewExpiresAtRangeRule(int min, int max) implements AllocationReviewRule {
    @Override
    public List<String> check(AllocationReview item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
