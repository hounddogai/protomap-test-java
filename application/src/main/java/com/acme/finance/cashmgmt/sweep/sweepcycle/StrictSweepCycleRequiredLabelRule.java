package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;
import java.util.List;

public record StrictSweepCycleRequiredLabelRule(String message) implements StrictSweepCycleRule {
    @Override
    public List<String> check(StrictSweepCycle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
