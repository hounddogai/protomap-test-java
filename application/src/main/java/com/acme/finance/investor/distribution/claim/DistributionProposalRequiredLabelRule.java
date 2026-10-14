package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;

public record DistributionProposalRequiredLabelRule(String message) implements DistributionProposalRule {
    @Override
    public List<String> check(DistributionProposal item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
