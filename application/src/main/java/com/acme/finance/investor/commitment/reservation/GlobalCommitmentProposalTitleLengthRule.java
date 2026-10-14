package com.acme.finance.investor.commitment.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentProposalTitleLengthRule(int maxLength) implements GlobalCommitmentProposalRule {
    @Override
    public List<String> check(GlobalCommitmentProposal item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
