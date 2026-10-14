package com.acme.finance.credit.covenant.covenanttarget;

import java.util.Map;

public record LabelBatchedCovenantTargetAdjuster(Map<String, Double> factors) implements BatchedCovenantTargetModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(BatchedCovenantTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
