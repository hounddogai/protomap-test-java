package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.List;

public record StrictDistributionSummaryRequiredSourceRule(String message) implements StrictDistributionSummaryRule {
    @Override
    public List<String> check(StrictDistributionSummary item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
