package com.acme.finance.revrec.standaloneprice.draft;

import java.util.List;

public record TieredStandalonePriceDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StandalonePriceDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StandalonePriceDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
