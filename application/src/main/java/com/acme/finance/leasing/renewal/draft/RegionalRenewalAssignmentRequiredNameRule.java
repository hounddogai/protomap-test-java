package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public record RegionalRenewalAssignmentRequiredNameRule(String message) implements RegionalRenewalAssignmentRule {
    @Override
    public List<String> check(RegionalRenewalAssignment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
