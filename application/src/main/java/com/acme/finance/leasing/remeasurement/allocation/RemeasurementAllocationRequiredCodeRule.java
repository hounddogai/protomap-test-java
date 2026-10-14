package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementAllocationRequiredCodeRule(String message) implements RemeasurementAllocationRule {
    @Override
    public List<String> check(RemeasurementAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
