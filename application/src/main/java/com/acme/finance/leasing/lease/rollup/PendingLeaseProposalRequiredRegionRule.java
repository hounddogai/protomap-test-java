package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public record PendingLeaseProposalRequiredRegionRule(String message) implements PendingLeaseProposalRule {
    @Override
    public List<String> check(PendingLeaseProposal item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
