package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;
import java.util.List;

public record StrictSweepCycleLabelLengthRule(int maxLength) implements StrictSweepCycleRule {
    @Override
    public List<String> check(StrictSweepCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
