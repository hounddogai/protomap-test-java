package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedTaxReturnCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedTaxReturnCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedTaxReturnCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
