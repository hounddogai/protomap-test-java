package com.acme.finance.spendctl.approvalchain.review;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ApprovalChainSegmentWorkflows {
    private ApprovalChainSegmentWorkflows() {}

    public static ApprovalChainSegmentManager newApprovalChainSegmentManager(ApprovalChainSegmentStore store, Clock clock, Registry flags) {
        return new ApprovalChainSegmentManager(
                store,
                ApprovalChainSegmentRules.defaultApprovalChainSegmentValidator(),
                clock,
                new ArrayList<>(),
                ApprovalChainSegmentEngines.defaultApprovalChainSegmentEngine(flags));
    }
}
