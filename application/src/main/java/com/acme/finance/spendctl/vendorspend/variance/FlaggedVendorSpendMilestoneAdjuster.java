package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVendorSpendMilestoneAdjuster(
        Registry flags,
        String flag,
        double percent) implements VendorSpendMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VendorSpendMilestone item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
