package com.acme.finance.leasing.rightofuse.request;

import java.util.List;

public record TieredLegacyRightOfUseDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyRightOfUseDraftStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyRightOfUseDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
