package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.List;

public record TieredVendorSpendThresholdApprovalLimitRangeRule(
        double min,
        double max) implements TieredVendorSpendThresholdRule {
    @Override
    public List<String> check(TieredVendorSpendThreshold item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
