package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingDistributionProposalRequiredPhoneRule(String message) implements PendingDistributionProposalRule {
    @Override
    public List<String> check(PendingDistributionProposal item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
