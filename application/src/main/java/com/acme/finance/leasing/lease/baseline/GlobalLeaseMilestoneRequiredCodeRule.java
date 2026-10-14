package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseMilestoneRequiredCodeRule(String message) implements GlobalLeaseMilestoneRule {
    @Override
    public List<String> check(GlobalLeaseMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
