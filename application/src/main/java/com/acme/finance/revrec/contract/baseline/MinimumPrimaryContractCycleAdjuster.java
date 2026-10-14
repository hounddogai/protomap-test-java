package com.acme.finance.revrec.contract.baseline;

public record MinimumPrimaryContractCycleAdjuster(double minimum) implements PrimaryContractCycleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryContractCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
