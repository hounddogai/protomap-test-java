package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.List;

public record TieredSweepCycleNameLengthRule(int maxLength) implements TieredSweepCycleRule {
    @Override
    public List<String> check(TieredSweepCycle item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
