package com.acme.finance.leasing.amortization.notice;

import java.util.List;

public record TieredLenientAmortizationLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientAmortizationLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientAmortizationLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
