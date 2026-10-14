package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.List;

public record CreditLineProposalRequiredTitleRule(String message) implements CreditLineProposalRule {
    @Override
    public List<String> check(CreditLineProposal item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
