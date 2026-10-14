package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;

public final class ApprovalChainEstimates {
    private ApprovalChainEstimates() {}

    /** Starts a approval chain estimate in status created. */
    public static ApprovalChainEstimate newApprovalChainEstimate(String code, String title) {
        return new ApprovalChainEstimate(
                code,
                title,
                new ArrayList<>(),
                "",
                "",
                0,
                0.0,
                "",
                "",
                0,
                0.0,
                ApprovalChainEstimateStatus.CREATED);
    }
}
