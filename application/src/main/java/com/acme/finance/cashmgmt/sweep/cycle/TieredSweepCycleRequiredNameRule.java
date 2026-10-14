package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.List;

public record TieredSweepCycleRequiredNameRule(String message) implements TieredSweepCycleRule {
    @Override
    public List<String> check(TieredSweepCycle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
