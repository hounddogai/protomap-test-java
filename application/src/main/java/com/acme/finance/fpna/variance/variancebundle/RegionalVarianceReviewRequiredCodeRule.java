package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record RegionalVarianceReviewRequiredCodeRule(String message) implements RegionalVarianceReviewRule {
    @Override
    public List<String> check(RegionalVarianceReview item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
