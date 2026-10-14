package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVendorSpendProfileAdjuster(
        Registry flags,
        String flag,
        double percent) implements VendorSpendProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VendorSpendProfile item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
