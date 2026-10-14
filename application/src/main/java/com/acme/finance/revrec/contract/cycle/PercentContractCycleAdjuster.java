package com.acme.finance.revrec.contract.cycle;

public record PercentContractCycleAdjuster(double percent) implements ContractCycleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ContractCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
