package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.Map;

public record NameStatutoryReturnCheckpointAdjuster(
        Map<String, Double> factors) implements StatutoryReturnCheckpointAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StatutoryReturnCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
