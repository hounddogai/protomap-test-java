package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledTaxLotCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledTaxLotCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledTaxLotCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
