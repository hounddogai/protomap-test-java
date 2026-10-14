package com.acme.finance.revrec.contract.ledger;

import java.util.List;

public record TieredPrimaryContractRequestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryContractRequestFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryContractRequest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
