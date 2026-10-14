package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;

public record DistributionProposalArchivedGuardRule(int limit) implements DistributionProposalRule {
    @Override
    public List<String> check(DistributionProposal item) {
        if (item.isArchived() && item.getRevision() > limit) {
            return new ArrayList<>(List.of(
                    String.format("revision %s exceeds %s while archived", item.getRevision(), limit)));
        }
        return new ArrayList<>();
    }
}
