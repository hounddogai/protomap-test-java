package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record StrictSpendLimitProposalRequiredLabelRule(String message) implements StrictSpendLimitProposalRule {
    @Override
    public List<String> check(StrictSpendLimitProposal item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
