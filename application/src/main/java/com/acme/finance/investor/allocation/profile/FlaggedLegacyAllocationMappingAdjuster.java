package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyAllocationMappingAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyAllocationMappingFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyAllocationMapping item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
