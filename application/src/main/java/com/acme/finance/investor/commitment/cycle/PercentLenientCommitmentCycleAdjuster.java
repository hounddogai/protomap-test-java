package com.acme.finance.investor.commitment.cycle;

public record PercentLenientCommitmentCycleAdjuster(double percent) implements LenientCommitmentCycleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientCommitmentCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
