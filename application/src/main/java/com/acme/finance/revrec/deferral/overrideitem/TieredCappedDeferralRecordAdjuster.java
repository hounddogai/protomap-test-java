package com.acme.finance.revrec.deferral.overrideitem;

import java.util.List;

public record TieredCappedDeferralRecordAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedDeferralRecordModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedDeferralRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
