package com.acme.finance.investor.distribution.proposal;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDistributionProposalRequiredTitleRule(String message) implements PrimaryDistributionProposalRule {
    @Override
    public List<String> check(PrimaryDistributionProposal item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
