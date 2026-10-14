package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVendorSpendRecordAdjuster(
        Registry flags,
        String flag,
        double percent) implements VendorSpendRecordFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VendorSpendRecord item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
