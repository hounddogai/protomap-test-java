package com.acme.finance.revrec.contract.variance;

import java.util.List;

public record TieredContractCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ContractCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ContractCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
