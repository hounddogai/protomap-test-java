package com.acme.finance.leasing.amortization.snapshot;

import java.util.Map;

public record ChannelAmortizationSnapshotAdjuster(Map<String, Double> factors) implements AmortizationSnapshotModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(AmortizationSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
