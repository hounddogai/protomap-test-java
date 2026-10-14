package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.List;

public record TieredAmortizationLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AmortizationLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AmortizationLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
