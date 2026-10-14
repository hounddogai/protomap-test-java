package com.acme.finance.spendctl.approvalchain.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ApprovalChainClaimWorkflows {
    private ApprovalChainClaimWorkflows() {}

    public static ApprovalChainClaimService newApprovalChainClaimService(ApprovalChainClaimStore store, Clock clock) {
        return new ApprovalChainClaimService(
                store,
                ApprovalChainClaimRules.defaultApprovalChainClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
