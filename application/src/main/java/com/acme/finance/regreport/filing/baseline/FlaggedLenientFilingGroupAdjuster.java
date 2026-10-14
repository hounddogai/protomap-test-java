package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientFilingGroupAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientFilingGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientFilingGroup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
