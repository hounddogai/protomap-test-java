package com.acme.finance.closeops.accrual.slot;

import java.util.List;

public record TieredPendingAccrualManifestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingAccrualManifestModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingAccrualManifest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
