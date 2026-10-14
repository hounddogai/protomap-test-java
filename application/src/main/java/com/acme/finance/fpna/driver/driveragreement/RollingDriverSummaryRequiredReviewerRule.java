package com.acme.finance.fpna.driver.driveragreement;

import java.util.ArrayList;
import java.util.List;

public record RollingDriverSummaryRequiredReviewerRule(String message) implements RollingDriverSummaryRule {
    @Override
    public List<String> check(RollingDriverSummary item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
