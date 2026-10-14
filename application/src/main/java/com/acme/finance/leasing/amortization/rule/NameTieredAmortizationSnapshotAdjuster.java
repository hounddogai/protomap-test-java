package com.acme.finance.leasing.amortization.rule;

import java.util.Map;

public record NameTieredAmortizationSnapshotAdjuster(
        Map<String, Double> factors) implements TieredAmortizationSnapshotModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TieredAmortizationSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
