package com.acme.finance.revrec.contract.contractagreement;

import java.util.List;

public record TieredContractMetricAdjuster(List<Double> bounds, List<Double> rates) implements ContractMetricModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ContractMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
