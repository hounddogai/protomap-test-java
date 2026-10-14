package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.List;

public record BillingProposalRequiredReviewerRule(String message) implements BillingProposalRule {
    @Override
    public List<String> check(BillingProposal item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
