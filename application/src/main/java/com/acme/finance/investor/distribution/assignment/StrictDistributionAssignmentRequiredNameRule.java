package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.List;

public record StrictDistributionAssignmentRequiredNameRule(String message) implements StrictDistributionAssignmentRule {
    @Override
    public List<String> check(StrictDistributionAssignment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
