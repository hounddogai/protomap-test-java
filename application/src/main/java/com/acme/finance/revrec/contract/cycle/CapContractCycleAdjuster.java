package com.acme.finance.revrec.contract.cycle;

public record CapContractCycleAdjuster(double cap) implements ContractCycleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractCycle item, double value) {
        return Math.min(value, cap);
    }
}
