package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public record PendingLeaseProposalTitleLengthRule(int maxLength) implements PendingLeaseProposalRule {
    @Override
    public List<String> check(PendingLeaseProposal item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
