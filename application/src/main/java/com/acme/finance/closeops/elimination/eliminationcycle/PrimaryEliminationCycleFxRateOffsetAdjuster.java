package com.acme.finance.closeops.elimination.eliminationcycle;

public record PrimaryEliminationCycleFxRateOffsetAdjuster(double weight) implements PrimaryEliminationCycleStep {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(PrimaryEliminationCycle item, double value) {
        return value + item.getFxRate() * weight;
    }
}
