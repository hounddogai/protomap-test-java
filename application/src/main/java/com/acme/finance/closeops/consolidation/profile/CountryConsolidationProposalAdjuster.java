package com.acme.finance.closeops.consolidation.profile;

import java.util.Map;

public record CountryConsolidationProposalAdjuster(
        Map<String, Double> factors) implements ConsolidationProposalAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ConsolidationProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
