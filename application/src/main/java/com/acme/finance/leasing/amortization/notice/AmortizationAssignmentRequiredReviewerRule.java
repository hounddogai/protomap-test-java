package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;

public record AmortizationAssignmentRequiredReviewerRule(String message) implements AmortizationAssignmentRule {
    @Override
    public List<String> check(AmortizationAssignment item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
