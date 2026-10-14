package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public record PendingVariancePolicyRequiredTitleRule(String message) implements PendingVariancePolicyRule {
    @Override
    public List<String> check(PendingVariancePolicy item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
