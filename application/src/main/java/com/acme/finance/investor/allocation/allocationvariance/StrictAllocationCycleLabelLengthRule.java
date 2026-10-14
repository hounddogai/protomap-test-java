package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.List;

public record StrictAllocationCycleLabelLengthRule(int maxLength) implements StrictAllocationCycleRule {
    @Override
    public List<String> check(StrictAllocationCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
