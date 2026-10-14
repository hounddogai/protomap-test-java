package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record LegacyApprovalChainAllocationPinnedGuardRule(int limit) implements LegacyApprovalChainAllocationRule {
    @Override
    public List<String> check(LegacyApprovalChainAllocation item) {
        if (item.isPinned() && item.getSequence() > limit) {
            return new ArrayList<>(List.of(
                    String.format("sequence %s exceeds %s while pinned", item.getSequence(), limit)));
        }
        return new ArrayList<>();
    }
}
