package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public record LeaseEstimateRequiredDescriptionRule(String message) implements LeaseEstimateRule {
    @Override
    public List<String> check(LeaseEstimate item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
