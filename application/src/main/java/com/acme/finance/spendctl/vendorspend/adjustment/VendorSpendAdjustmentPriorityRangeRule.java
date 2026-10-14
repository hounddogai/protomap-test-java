package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendAdjustmentPriorityRangeRule(int min, int max) implements VendorSpendAdjustmentRule {
    @Override
    public List<String> check(VendorSpendAdjustment item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
