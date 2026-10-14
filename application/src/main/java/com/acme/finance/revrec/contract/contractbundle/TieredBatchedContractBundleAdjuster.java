package com.acme.finance.revrec.contract.contractbundle;

import java.util.List;

public record TieredBatchedContractBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedContractBundleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedContractBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
