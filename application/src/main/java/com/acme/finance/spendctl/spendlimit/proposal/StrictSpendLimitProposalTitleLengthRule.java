package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record StrictSpendLimitProposalTitleLengthRule(int maxLength) implements StrictSpendLimitProposalRule {
    @Override
    public List<String> check(StrictSpendLimitProposal item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
