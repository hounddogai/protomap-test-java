package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientFilingWindowAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientFilingWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientFilingWindow item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
