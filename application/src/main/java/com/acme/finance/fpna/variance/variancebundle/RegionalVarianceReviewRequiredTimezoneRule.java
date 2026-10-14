package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record RegionalVarianceReviewRequiredTimezoneRule(String message) implements RegionalVarianceReviewRule {
    @Override
    public List<String> check(RegionalVarianceReview item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
