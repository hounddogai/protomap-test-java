package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record RegionalVarianceReviewCodeLengthRule(int maxLength) implements RegionalVarianceReviewRule {
    @Override
    public List<String> check(RegionalVarianceReview item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
