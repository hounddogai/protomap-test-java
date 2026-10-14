package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryProvisionSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryProvisionSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryProvisionSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
