package com.acme.finance.fpna.driver.milestone;

import java.util.Map;

public record UnitBatchedDriverProposalAdjuster(Map<String, Double> factors) implements BatchedDriverProposalAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(BatchedDriverProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
