package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDistributionCheckpointCategoryLengthRule(
        int maxLength) implements AdaptiveDistributionCheckpointRule {
    @Override
    public List<String> check(AdaptiveDistributionCheckpoint item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
