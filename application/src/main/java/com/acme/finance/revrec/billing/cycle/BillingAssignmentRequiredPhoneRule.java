package com.acme.finance.revrec.billing.cycle;

import java.util.ArrayList;
import java.util.List;

public record BillingAssignmentRequiredPhoneRule(String message) implements BillingAssignmentRule {
    @Override
    public List<String> check(BillingAssignment item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
