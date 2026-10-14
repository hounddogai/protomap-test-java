package com.acme.finance.revrec.contract.baseline;

public record PercentPrimaryContractCycleAdjuster(double percent) implements PrimaryContractCycleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryContractCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
