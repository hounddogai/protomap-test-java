package com.acme.finance.revrec.contract.contractbundle;

public record MinimumBatchedContractBundleAdjuster(double minimum) implements BatchedContractBundleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedContractBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
