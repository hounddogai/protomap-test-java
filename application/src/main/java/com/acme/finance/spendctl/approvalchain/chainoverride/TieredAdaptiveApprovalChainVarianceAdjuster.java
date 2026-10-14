package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.List;

public record TieredAdaptiveApprovalChainVarianceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveApprovalChainVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveApprovalChainVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
