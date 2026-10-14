package com.acme.finance.revrec.contract.variance;

public record PercentContractCheckpointAdjuster(double percent) implements ContractCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ContractCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
