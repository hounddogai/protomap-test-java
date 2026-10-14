package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendMilestoneCapacityRangeRule(
        int min,
        int max) implements RegionalVendorSpendMilestoneRule {
    @Override
    public List<String> check(RegionalVendorSpendMilestone item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
