package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record RegionalCapitalCallEstimateRequiredGlAccountRule(
        String message) implements RegionalCapitalCallEstimateRule {
    @Override
    public List<String> check(RegionalCapitalCallEstimate item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
