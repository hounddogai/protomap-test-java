package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.List;

public record BillingProposalTitleLengthRule(int maxLength) implements BillingProposalRule {
    @Override
    public List<String> check(BillingProposal item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
