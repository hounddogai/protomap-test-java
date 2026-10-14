package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.List;

public record ManualVendorSpendThresholdRequiredOwnerIdRule(String message) implements ManualVendorSpendThresholdRule {
    @Override
    public List<String> check(ManualVendorSpendThreshold item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
