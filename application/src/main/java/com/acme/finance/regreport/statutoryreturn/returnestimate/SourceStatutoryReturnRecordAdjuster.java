package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.Map;

public record SourceStatutoryReturnRecordAdjuster(Map<String, Double> factors) implements StatutoryReturnRecordFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(StatutoryReturnRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
