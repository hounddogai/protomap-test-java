package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.List;

public record RollingRenewalMilestoneRequiredCodeRule(String message) implements RollingRenewalMilestoneRule {
    @Override
    public List<String> check(RollingRenewalMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
