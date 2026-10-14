package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDistributionMappingAdjuster(
        Registry flags,
        String flag,
        double percent) implements DistributionMappingModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DistributionMapping item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
