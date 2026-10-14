package com.acme.finance.revrec.contract.contractbundle;

public record MinimumBatchedContractProfileAdjuster(double minimum) implements BatchedContractProfileModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedContractProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
