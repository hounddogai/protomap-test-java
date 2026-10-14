package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.List;

public record TieredCashPositionClaimAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CashPositionClaimStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CashPositionClaim item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
