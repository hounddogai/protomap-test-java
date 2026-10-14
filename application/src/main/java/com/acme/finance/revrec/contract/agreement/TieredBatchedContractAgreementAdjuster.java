package com.acme.finance.revrec.contract.agreement;

import java.util.List;

public record TieredBatchedContractAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedContractAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedContractAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
