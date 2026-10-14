package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedApprovalChainAssignmentRules {
    private BatchedApprovalChainAssignmentRules() {}

    public static BatchedApprovalChainAssignmentValidator defaultBatchedApprovalChainAssignmentValidator() {
        return new BatchedApprovalChainAssignmentValidator(
                new ArrayList<>(List.of(
                        new BatchedApprovalChainAssignmentNameLengthRule(3600),
                        new BatchedApprovalChainAssignmentLedgerCodeLengthRule(3600),
                        new BatchedApprovalChainAssignmentValueDateRangeRule(32, 86400),
                        new BatchedApprovalChainAssignmentAllowedChannelRule(
                                new ArrayList<>(List.of("pending", "batched", "rolling"))),
                        new BatchedApprovalChainAssignmentArchivedGuardRule(80))));
    }
}
