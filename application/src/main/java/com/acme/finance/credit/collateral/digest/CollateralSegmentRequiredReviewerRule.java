package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public record CollateralSegmentRequiredReviewerRule(String message) implements CollateralSegmentRule {
    @Override
    public List<String> check(CollateralSegment item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
