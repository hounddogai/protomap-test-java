package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendSnapshotDescriptionLengthRule(int maxLength) implements VendorSpendSnapshotRule {
    @Override
    public List<String> check(VendorSpendSnapshot item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
