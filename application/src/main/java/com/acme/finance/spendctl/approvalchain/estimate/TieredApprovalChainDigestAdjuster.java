package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.List;

public record TieredApprovalChainDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ApprovalChainDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ApprovalChainDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
