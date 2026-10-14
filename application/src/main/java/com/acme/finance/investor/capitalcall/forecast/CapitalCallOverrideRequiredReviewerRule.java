package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallOverrideRequiredReviewerRule(String message) implements CapitalCallOverrideRule {
    @Override
    public List<String> check(CapitalCallOverride item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
