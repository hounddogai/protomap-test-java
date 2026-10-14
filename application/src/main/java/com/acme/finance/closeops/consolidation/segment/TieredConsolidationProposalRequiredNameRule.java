package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public record TieredConsolidationProposalRequiredNameRule(String message) implements TieredConsolidationProposalRule {
    @Override
    public List<String> check(TieredConsolidationProposal item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
