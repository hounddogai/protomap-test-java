package com.acme.finance.spendctl.spendlimit.window;

import java.util.Map;

public record CategorySpendLimitProposalAdjuster(Map<String, Double> factors) implements SpendLimitProposalAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(SpendLimitProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
