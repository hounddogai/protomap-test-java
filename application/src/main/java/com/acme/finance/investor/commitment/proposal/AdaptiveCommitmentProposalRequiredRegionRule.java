package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCommitmentProposalRequiredRegionRule(String message) implements AdaptiveCommitmentProposalRule {
    @Override
    public List<String> check(AdaptiveCommitmentProposal item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
