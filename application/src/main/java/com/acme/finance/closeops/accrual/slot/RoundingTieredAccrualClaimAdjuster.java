package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredAccrualClaimAdjuster(double step) implements TieredAccrualClaimModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredAccrualClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
