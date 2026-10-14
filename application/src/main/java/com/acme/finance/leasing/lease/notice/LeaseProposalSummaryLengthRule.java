package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public record LeaseProposalSummaryLengthRule(int maxLength) implements LeaseProposalRule {
    @Override
    public List<String> check(LeaseProposal item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
