package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.flags.Registry;

public record FlaggedProvisionAdjustmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements ProvisionAdjustmentStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ProvisionAdjustment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
