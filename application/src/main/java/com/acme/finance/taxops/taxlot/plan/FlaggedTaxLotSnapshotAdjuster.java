package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTaxLotSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements TaxLotSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TaxLotSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
