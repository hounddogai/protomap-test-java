package com.acme.finance.credit.creditline.proposal;

import java.util.Map;

public record SourceRollingCreditLineProposalAdjuster(
        Map<String, Double> factors) implements RollingCreditLineProposalFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(RollingCreditLineProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
