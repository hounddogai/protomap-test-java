package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.List;

public record ManualVendorSpendThresholdOwnerIdLengthRule(int maxLength) implements ManualVendorSpendThresholdRule {
    @Override
    public List<String> check(ManualVendorSpendThreshold item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
