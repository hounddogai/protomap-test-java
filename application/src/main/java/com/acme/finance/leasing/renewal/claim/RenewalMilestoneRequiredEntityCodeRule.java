package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public record RenewalMilestoneRequiredEntityCodeRule(String message) implements RenewalMilestoneRule {
    @Override
    public List<String> check(RenewalMilestone item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
