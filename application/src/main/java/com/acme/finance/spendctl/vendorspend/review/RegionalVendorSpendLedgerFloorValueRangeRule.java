package com.acme.finance.spendctl.vendorspend.review;

import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendLedgerFloorValueRangeRule(
        double min,
        double max) implements RegionalVendorSpendLedgerRule {
    @Override
    public List<String> check(RegionalVendorSpendLedger item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
