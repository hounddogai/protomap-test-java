package com.acme.finance.revrec.billing.cycle;

import java.util.ArrayList;
import java.util.List;

public record BillingAssignmentRequiredTitleRule(String message) implements BillingAssignmentRule {
    @Override
    public List<String> check(BillingAssignment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
