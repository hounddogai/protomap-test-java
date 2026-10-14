package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public record LegacyNavProposalRequiredLabelRule(String message) implements LegacyNavProposalRule {
    @Override
    public List<String> check(LegacyNavProposal item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
