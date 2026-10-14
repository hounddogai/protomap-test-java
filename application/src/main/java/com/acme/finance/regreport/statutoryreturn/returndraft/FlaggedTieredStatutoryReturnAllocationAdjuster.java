package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTieredStatutoryReturnAllocationAdjuster(
        Registry flags,
        String flag,
        double percent) implements TieredStatutoryReturnAllocationStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TieredStatutoryReturnAllocation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
