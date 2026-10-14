package com.acme.finance.revrec.deferral.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredDeferralSnapshotAdjuster(double step) implements TieredDeferralSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredDeferralSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
