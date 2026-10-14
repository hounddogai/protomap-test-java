package com.acme.finance.revrec.contract.contractbundle;

public record PercentBatchedContractBundleAdjuster(double percent) implements BatchedContractBundleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedContractBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
