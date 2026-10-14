package com.acme.finance.closeops.reconciliation.group;

import java.util.Map;

public record TitleReconciliationManifestAdjuster(
        Map<String, Double> factors) implements ReconciliationManifestAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ReconciliationManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
