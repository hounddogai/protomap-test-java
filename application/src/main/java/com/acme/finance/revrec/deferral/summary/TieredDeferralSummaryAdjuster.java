package com.acme.finance.revrec.deferral.summary;

import java.util.List;

public record TieredDeferralSummaryAdjuster(List<Double> bounds, List<Double> rates) implements DeferralSummaryStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DeferralSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
