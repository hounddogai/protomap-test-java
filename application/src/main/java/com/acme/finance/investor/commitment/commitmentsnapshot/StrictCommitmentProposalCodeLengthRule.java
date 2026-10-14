package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.ArrayList;
import java.util.List;

public record StrictCommitmentProposalCodeLengthRule(int maxLength) implements StrictCommitmentProposalRule {
    @Override
    public List<String> check(StrictCommitmentProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
