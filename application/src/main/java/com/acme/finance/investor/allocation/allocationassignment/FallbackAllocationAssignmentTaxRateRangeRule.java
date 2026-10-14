package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationAssignmentTaxRateRangeRule(
        double min,
        double max) implements FallbackAllocationAssignmentRule {
    @Override
    public List<String> check(FallbackAllocationAssignment item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
