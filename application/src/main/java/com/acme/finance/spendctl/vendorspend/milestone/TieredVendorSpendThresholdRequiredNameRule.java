package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.List;

public record TieredVendorSpendThresholdRequiredNameRule(String message) implements TieredVendorSpendThresholdRule {
    @Override
    public List<String> check(TieredVendorSpendThreshold item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
