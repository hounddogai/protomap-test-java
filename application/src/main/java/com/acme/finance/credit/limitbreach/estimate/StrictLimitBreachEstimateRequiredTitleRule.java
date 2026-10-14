package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.List;

public record StrictLimitBreachEstimateRequiredTitleRule(String message) implements StrictLimitBreachEstimateRule {
    @Override
    public List<String> check(StrictLimitBreachEstimate item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
