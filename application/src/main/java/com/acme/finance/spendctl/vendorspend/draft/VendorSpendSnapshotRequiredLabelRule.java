package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendSnapshotRequiredLabelRule(String message) implements VendorSpendSnapshotRule {
    @Override
    public List<String> check(VendorSpendSnapshot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
