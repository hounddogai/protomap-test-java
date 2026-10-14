package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualCovenantTierAdjuster(double step) implements ManualCovenantTierAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualCovenantTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
