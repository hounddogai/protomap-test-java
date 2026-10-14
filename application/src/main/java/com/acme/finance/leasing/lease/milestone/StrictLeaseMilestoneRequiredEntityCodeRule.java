package com.acme.finance.leasing.lease.milestone;

import java.util.ArrayList;
import java.util.List;

public record StrictLeaseMilestoneRequiredEntityCodeRule(String message) implements StrictLeaseMilestoneRule {
    @Override
    public List<String> check(StrictLeaseMilestone item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
