package com.acme.finance.revrec.contract.forecast;

import java.util.List;

public record TieredContractTargetAdjuster(List<Double> bounds, List<Double> rates) implements ContractTargetStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ContractTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
