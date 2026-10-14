package com.acme.finance.closeops.accrual.notice;

import java.util.List;

public record TieredAccrualWindowAdjuster(List<Double> bounds, List<Double> rates) implements AccrualWindowStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AccrualWindow item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
