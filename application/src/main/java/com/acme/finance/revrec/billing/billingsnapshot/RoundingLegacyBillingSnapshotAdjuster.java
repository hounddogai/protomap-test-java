package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyBillingSnapshotAdjuster(double step) implements LegacyBillingSnapshotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyBillingSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
