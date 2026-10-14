package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.ArrayList;
import java.util.List;

public record GlobalRenewalProposalRequiredNameRule(String message) implements GlobalRenewalProposalRule {
    @Override
    public List<String> check(GlobalRenewalProposal item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
