package com.acme.finance.spendctl.approvalchain.batch;

import java.util.Map;

public record TitleApprovalChainBatchAdjuster(Map<String, Double> factors) implements ApprovalChainBatchFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ApprovalChainBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
