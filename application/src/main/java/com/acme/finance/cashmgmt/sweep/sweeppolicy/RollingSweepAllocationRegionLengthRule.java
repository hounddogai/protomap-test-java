package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public record RollingSweepAllocationRegionLengthRule(int maxLength) implements RollingSweepAllocationRule {
    @Override
    public List<String> check(RollingSweepAllocation item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
