package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedCovenantTargetAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedCovenantTargetModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedCovenantTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
