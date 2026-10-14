package com.acme.finance.fpna.variance.target;

import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceTargetReviewerLengthRule(int maxLength) implements LegacyVarianceTargetRule {
    @Override
    public List<String> check(LegacyVarianceTarget item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
