package com.acme.finance.revrec.deferral.window;

import java.util.Map;

public record NamePendingDeferralCheckpointAdjuster(
        Map<String, Double> factors) implements PendingDeferralCheckpointAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PendingDeferralCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
