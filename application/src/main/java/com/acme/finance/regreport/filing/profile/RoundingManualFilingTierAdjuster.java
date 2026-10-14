package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualFilingTierAdjuster(double step) implements ManualFilingTierAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualFilingTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
