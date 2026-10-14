package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryRightOfUseTierAdjuster(double step) implements PrimaryRightOfUseTierStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryRightOfUseTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
