package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendSnapshotRequiredDescriptionRule(String message) implements VendorSpendSnapshotRule {
    @Override
    public List<String> check(VendorSpendSnapshot item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
