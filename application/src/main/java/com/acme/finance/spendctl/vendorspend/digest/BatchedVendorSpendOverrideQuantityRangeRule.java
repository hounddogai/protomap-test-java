package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;

public record BatchedVendorSpendOverrideQuantityRangeRule(int min, int max) implements BatchedVendorSpendOverrideRule {
    @Override
    public List<String> check(BatchedVendorSpendOverride item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
