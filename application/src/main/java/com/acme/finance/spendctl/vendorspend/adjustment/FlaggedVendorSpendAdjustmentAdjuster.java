package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVendorSpendAdjustmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements VendorSpendAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VendorSpendAdjustment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
