package com.acme.finance.revrec.deferral.request;

import java.util.List;

public record TieredDeferralRequestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DeferralRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DeferralRequest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
