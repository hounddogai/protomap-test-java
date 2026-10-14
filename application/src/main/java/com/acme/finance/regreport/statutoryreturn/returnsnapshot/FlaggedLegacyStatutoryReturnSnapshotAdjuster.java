package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyStatutoryReturnSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyStatutoryReturnSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyStatutoryReturnSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
