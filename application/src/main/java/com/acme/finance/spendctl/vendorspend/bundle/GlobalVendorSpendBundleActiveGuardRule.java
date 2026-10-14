package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public record GlobalVendorSpendBundleActiveGuardRule(int limit) implements GlobalVendorSpendBundleRule {
    @Override
    public List<String> check(GlobalVendorSpendBundle item) {
        if (item.isActive() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while active", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
