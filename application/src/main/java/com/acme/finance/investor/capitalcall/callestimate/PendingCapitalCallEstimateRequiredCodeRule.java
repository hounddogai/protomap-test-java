package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.List;

public record PendingCapitalCallEstimateRequiredCodeRule(String message) implements PendingCapitalCallEstimateRule {
    @Override
    public List<String> check(PendingCapitalCallEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
