package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallEstimateRequiredCodeRule(String message) implements CapitalCallEstimateRule {
    @Override
    public List<String> check(CapitalCallEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
