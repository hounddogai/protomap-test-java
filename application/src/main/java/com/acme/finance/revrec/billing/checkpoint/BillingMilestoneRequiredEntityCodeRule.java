package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record BillingMilestoneRequiredEntityCodeRule(String message) implements BillingMilestoneRule {
    @Override
    public List<String> check(BillingMilestone item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
