package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.List;

public record ScheduledSweepPolicyRequiredCodeRule(String message) implements ScheduledSweepPolicyRule {
    @Override
    public List<String> check(ScheduledSweepPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
