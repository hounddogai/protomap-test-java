package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalValidationSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalValidationSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalValidationSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
