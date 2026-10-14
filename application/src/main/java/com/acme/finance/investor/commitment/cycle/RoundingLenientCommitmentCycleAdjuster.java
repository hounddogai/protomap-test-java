package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientCommitmentCycleAdjuster(double step) implements LenientCommitmentCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientCommitmentCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
