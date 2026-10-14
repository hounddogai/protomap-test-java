package com.acme.finance.revrec.contract.baseline;

public record CapPrimaryContractCycleAdjuster(double cap) implements PrimaryContractCycleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryContractCycle item, double value) {
        return Math.min(value, cap);
    }
}
