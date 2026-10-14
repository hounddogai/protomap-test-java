package com.acme.finance.cashmgmt.sweep.score;

import java.util.Map;

public record TitleSweepProposalAdjuster(Map<String, Double> factors) implements SweepProposalModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SweepProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
