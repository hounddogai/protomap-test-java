package com.acme.finance.taxops.taxreturn.batch;

import java.util.Map;

public record TitleScheduledTaxReturnProposalAdjuster(
        Map<String, Double> factors) implements ScheduledTaxReturnProposalFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledTaxReturnProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
