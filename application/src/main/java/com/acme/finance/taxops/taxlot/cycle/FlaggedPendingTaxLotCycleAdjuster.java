package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingTaxLotCycleAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingTaxLotCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingTaxLotCycle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
