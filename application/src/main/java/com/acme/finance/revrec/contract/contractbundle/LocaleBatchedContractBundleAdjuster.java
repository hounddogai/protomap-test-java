package com.acme.finance.revrec.contract.contractbundle;

import java.util.Map;

public record LocaleBatchedContractBundleAdjuster(Map<String, Double> factors) implements BatchedContractBundleFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(BatchedContractBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
