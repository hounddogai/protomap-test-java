package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.Map;

public record SourceStatutoryReturnClaimAdjuster(Map<String, Double> factors) implements StatutoryReturnClaimFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(StatutoryReturnClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
