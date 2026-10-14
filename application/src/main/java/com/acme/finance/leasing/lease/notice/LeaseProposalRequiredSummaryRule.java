package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public record LeaseProposalRequiredSummaryRule(String message) implements LeaseProposalRule {
    @Override
    public List<String> check(LeaseProposal item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
