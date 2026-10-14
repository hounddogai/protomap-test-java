package com.acme.finance.revrec.contract.contractbundle;

public record BatchedContractBundleMinimumOffsetAdjuster(double weight) implements BatchedContractBundleFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(BatchedContractBundle item, double value) {
        return value + item.getMinimum() * weight;
    }
}
