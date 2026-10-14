package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.List;

public record ScheduledSweepPolicyRequiredLabelRule(String message) implements ScheduledSweepPolicyRule {
    @Override
    public List<String> check(ScheduledSweepPolicy item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
