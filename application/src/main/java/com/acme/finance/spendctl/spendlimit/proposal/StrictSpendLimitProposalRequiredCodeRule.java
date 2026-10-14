package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record StrictSpendLimitProposalRequiredCodeRule(String message) implements StrictSpendLimitProposalRule {
    @Override
    public List<String> check(StrictSpendLimitProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
