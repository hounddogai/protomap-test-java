package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.HashMap;

public final class ApprovalChainMilestones {
    private ApprovalChainMilestones() {}

    /** Starts a approval chain milestone in status draft. */
    public static ApprovalChainMilestone newApprovalChainMilestone(String code, String label) {
        return new ApprovalChainMilestone(
                code,
                label,
                0.0,
                0.0,
                "",
                0,
                0.0,
                new HashMap<>(),
                ApprovalChainMilestoneStatus.DRAFT);
    }
}
