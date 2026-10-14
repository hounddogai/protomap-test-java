package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public record BatchedApprovalChainAssignmentArchivedGuardRule(int limit) implements BatchedApprovalChainAssignmentRule {
    @Override
    public List<String> check(BatchedApprovalChainAssignment item) {
        if (item.isArchived() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while archived", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
