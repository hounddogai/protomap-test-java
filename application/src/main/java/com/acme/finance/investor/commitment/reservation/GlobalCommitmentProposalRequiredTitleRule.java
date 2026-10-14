package com.acme.finance.investor.commitment.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentProposalRequiredTitleRule(String message) implements GlobalCommitmentProposalRule {
    @Override
    public List<String> check(GlobalCommitmentProposal item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
