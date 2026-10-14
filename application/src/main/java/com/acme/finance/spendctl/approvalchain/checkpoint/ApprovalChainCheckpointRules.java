package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainCheckpointRules {
    private ApprovalChainCheckpointRules() {}

    public static ApprovalChainCheckpointValidator defaultApprovalChainCheckpointValidator() {
        return new ApprovalChainCheckpointValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainCheckpointPriorityRangeRule(80, 86400),
                        new ApprovalChainCheckpointRequiredGlAccountRule("approval chain checkpoint needs a value"),
                        new ApprovalChainCheckpointMinimumRangeRule(6.1, 1083.2),
                        new ApprovalChainCheckpointCodePrefixRule("ACM"))));
    }
}
