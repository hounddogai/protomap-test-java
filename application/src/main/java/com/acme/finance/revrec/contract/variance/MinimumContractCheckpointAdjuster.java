package com.acme.finance.revrec.contract.variance;

public record MinimumContractCheckpointAdjuster(double minimum) implements ContractCheckpointModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
