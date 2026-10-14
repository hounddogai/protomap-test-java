package com.acme.finance.investor.commitment.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CommitmentProposalOwnerIdLengthRule(int maxLength) implements CommitmentProposalRule {
    @Override
    public List<String> check(CommitmentProposal item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
