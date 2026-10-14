package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.List;

public record StrictAllocationCycleRequiredRegionRule(String message) implements StrictAllocationCycleRule {
    @Override
    public List<String> check(StrictAllocationCycle item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
