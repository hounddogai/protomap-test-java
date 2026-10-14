package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPlanVersionDigestRequiredReviewerRule(String message) implements PrimaryPlanVersionDigestRule {
    @Override
    public List<String> check(PrimaryPlanVersionDigest item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
