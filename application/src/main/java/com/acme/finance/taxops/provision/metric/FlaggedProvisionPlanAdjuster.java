package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedProvisionPlanAdjuster(Registry flags, String flag, double percent) implements ProvisionPlanFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ProvisionPlan item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
