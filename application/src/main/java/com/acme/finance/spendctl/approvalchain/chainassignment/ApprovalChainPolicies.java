package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;

public final class ApprovalChainPolicies {
    private ApprovalChainPolicies() {}

    /** Starts a approval chain policy in status planned. */
    public static ApprovalChainPolicy newApprovalChainPolicy(String code, String name) {
        return new ApprovalChainPolicy(
                code,
                name,
                0.0,
                new ArrayList<>(),
                0.0,
                0.0,
                "",
                "",
                "",
                0.0,
                0.0,
                ApprovalChainPolicyStatus.PLANNED);
    }
}
