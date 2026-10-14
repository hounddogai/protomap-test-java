package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVendorSpendVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements VendorSpendVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VendorSpendVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
