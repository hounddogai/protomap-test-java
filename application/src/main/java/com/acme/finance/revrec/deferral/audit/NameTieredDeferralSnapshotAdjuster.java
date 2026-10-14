package com.acme.finance.revrec.deferral.audit;

import java.util.Map;

public record NameTieredDeferralSnapshotAdjuster(
        Map<String, Double> factors) implements TieredDeferralSnapshotModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TieredDeferralSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
