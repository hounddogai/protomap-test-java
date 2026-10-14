package com.acme.finance.revrec.deferral.summary;

import java.util.Map;

public record NameDeferralCheckpointAdjuster(Map<String, Double> factors) implements DeferralCheckpointStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(DeferralCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
