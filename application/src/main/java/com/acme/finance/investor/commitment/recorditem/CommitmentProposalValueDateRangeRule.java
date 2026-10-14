package com.acme.finance.investor.commitment.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CommitmentProposalValueDateRangeRule(int min, int max) implements CommitmentProposalRule {
    @Override
    public List<String> check(CommitmentProposal item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
