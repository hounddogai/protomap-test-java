package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultReconciliationDigestAdjuster(double step) implements DefaultReconciliationDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultReconciliationDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
