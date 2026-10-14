package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public record LeaseMilestoneRequiredLabelRule(String message) implements LeaseMilestoneRule {
    @Override
    public List<String> check(LeaseMilestone item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
