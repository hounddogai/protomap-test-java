package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record WeightedApprovalChainClaimApprovedGuardRule(int limit) implements WeightedApprovalChainClaimRule {
    @Override
    public List<String> check(WeightedApprovalChainClaim item) {
        if (item.isApproved() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while approved", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
