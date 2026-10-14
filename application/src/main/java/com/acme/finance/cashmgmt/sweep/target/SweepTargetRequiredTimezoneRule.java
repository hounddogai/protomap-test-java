package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public record SweepTargetRequiredTimezoneRule(String message) implements SweepTargetRule {
    @Override
    public List<String> check(SweepTarget item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
