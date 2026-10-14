package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.List;

public record StrictDistributionAssignmentRequiredCodeRule(String message) implements StrictDistributionAssignmentRule {
    @Override
    public List<String> check(StrictDistributionAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
