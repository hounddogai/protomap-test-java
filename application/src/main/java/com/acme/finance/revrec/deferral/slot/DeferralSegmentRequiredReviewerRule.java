package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;

public record DeferralSegmentRequiredReviewerRule(String message) implements DeferralSegmentRule {
    @Override
    public List<String> check(DeferralSegment item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
