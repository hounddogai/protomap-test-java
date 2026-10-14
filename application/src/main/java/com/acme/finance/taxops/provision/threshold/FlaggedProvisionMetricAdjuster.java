package com.acme.finance.taxops.provision.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedProvisionMetricAdjuster(
        Registry flags,
        String flag,
        double percent) implements ProvisionMetricModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ProvisionMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
