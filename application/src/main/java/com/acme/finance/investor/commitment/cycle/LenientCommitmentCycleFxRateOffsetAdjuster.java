package com.acme.finance.investor.commitment.cycle;

public record LenientCommitmentCycleFxRateOffsetAdjuster(double weight) implements LenientCommitmentCycleModifier {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(LenientCommitmentCycle item, double value) {
        return value + item.getFxRate() * weight;
    }
}
