package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public record CappedDistributionProposalRevisionRangeRule(int min, int max) implements CappedDistributionProposalRule {
    @Override
    public List<String> check(CappedDistributionProposal item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
