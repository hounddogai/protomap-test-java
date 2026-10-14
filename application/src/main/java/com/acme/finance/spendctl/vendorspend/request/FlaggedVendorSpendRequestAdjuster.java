package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVendorSpendRequestAdjuster(
        Registry flags,
        String flag,
        double percent) implements VendorSpendRequestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VendorSpendRequest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
