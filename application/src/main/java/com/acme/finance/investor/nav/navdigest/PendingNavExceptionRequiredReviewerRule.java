package com.acme.finance.investor.nav.navdigest;

import java.util.ArrayList;
import java.util.List;

public record PendingNavExceptionRequiredReviewerRule(String message) implements PendingNavExceptionRule {
    @Override
    public List<String> check(PendingNavException item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
