package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public record LeaseProposalActiveGuardRule(int limit) implements LeaseProposalRule {
    @Override
    public List<String> check(LeaseProposal item) {
        if (item.isActive() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while active", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
