package com.acme.finance.revrec.contract.contractbundle;

import java.util.List;

public record TieredBatchedContractProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedContractProfileModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedContractProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
