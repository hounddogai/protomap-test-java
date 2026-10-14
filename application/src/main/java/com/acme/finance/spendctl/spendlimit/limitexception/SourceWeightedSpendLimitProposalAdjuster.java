package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.Map;

public record SourceWeightedSpendLimitProposalAdjuster(
        Map<String, Double> factors) implements WeightedSpendLimitProposalModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(WeightedSpendLimitProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
