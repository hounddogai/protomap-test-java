package com.acme.finance.closeops.accrual.slot;

import java.util.Map;

public record TitlePendingAccrualManifestAdjuster(
        Map<String, Double> factors) implements PendingAccrualManifestModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingAccrualManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
