package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;

public record DeferralSegmentReviewerLengthRule(int maxLength) implements DeferralSegmentRule {
    @Override
    public List<String> check(DeferralSegment item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
