package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public record TieredConsolidationProposalRateRangeRule(
        double min,
        double max) implements TieredConsolidationProposalRule {
    @Override
    public List<String> check(TieredConsolidationProposal item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
