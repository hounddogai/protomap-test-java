package com.acme.finance.taxops.nexus.proposal;

import java.util.ArrayList;
import java.util.List;

public record NexusProposalRequiredFiscalPeriodRule(String message) implements NexusProposalRule {
    @Override
    public List<String> check(NexusProposal item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
