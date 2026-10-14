package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCommitmentProposalCodeLengthRule(int maxLength) implements AdaptiveCommitmentProposalRule {
    @Override
    public List<String> check(AdaptiveCommitmentProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
