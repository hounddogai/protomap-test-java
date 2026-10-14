package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record RegionalVarianceReviewTimezoneLengthRule(int maxLength) implements RegionalVarianceReviewRule {
    @Override
    public List<String> check(RegionalVarianceReview item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
