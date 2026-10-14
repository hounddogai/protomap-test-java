package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.Map;

public record LabelBatchedStatutoryReturnClaimAdjuster(
        Map<String, Double> factors) implements BatchedStatutoryReturnClaimAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(BatchedStatutoryReturnClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
