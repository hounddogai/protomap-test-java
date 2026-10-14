package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.List;

public record StrictAllocationCycleRequiredCodeRule(String message) implements StrictAllocationCycleRule {
    @Override
    public List<String> check(StrictAllocationCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
