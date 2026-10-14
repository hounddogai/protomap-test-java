package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.flags.Registry;

public record FlaggedValidationEntryAdjuster(
        Registry flags,
        String flag,
        double percent) implements ValidationEntryFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ValidationEntry item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
