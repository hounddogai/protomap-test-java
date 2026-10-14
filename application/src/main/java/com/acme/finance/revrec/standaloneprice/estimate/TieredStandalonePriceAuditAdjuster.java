package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.List;

public record TieredStandalonePriceAuditAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StandalonePriceAuditFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StandalonePriceAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
