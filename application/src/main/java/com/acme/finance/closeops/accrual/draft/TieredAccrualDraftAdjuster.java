package com.acme.finance.closeops.accrual.draft;

import java.util.List;

public record TieredAccrualDraftAdjuster(List<Double> bounds, List<Double> rates) implements AccrualDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AccrualDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
