package com.acme.finance.closeops.accrual.manifest;

import java.util.Map;

public record TitleAccrualManifestAdjuster(Map<String, Double> factors) implements AccrualManifestAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AccrualManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
