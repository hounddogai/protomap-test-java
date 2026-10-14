package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictEliminationExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictEliminationExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictEliminationException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
