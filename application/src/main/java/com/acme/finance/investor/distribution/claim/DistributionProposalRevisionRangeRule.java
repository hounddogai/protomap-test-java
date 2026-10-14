package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;

public record DistributionProposalRevisionRangeRule(int min, int max) implements DistributionProposalRule {
    @Override
    public List<String> check(DistributionProposal item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
