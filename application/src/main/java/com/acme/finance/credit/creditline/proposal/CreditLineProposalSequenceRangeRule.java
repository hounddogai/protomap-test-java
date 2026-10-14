package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.List;

public record CreditLineProposalSequenceRangeRule(int min, int max) implements CreditLineProposalRule {
    @Override
    public List<String> check(CreditLineProposal item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
