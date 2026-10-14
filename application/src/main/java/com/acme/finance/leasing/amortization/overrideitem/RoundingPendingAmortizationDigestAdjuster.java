package com.acme.finance.leasing.amortization.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingAmortizationDigestAdjuster(double step) implements PendingAmortizationDigestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingAmortizationDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
