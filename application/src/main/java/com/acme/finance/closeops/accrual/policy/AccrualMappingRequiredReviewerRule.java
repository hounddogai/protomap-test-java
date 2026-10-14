package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.List;

public record AccrualMappingRequiredReviewerRule(String message) implements AccrualMappingRule {
    @Override
    public List<String> check(AccrualMapping item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
