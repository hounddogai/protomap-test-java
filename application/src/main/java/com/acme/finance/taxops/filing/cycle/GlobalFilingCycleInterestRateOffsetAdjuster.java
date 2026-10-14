package com.acme.finance.taxops.filing.cycle;

public record GlobalFilingCycleInterestRateOffsetAdjuster(double weight) implements GlobalFilingCycleFactor {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(GlobalFilingCycle item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
