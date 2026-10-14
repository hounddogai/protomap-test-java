package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public record LeaseMilestoneRequiredExternalRefRule(String message) implements LeaseMilestoneRule {
    @Override
    public List<String> check(LeaseMilestone item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
