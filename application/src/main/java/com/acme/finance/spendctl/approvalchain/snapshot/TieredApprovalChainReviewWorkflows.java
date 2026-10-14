package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredApprovalChainReviewWorkflows {
    private TieredApprovalChainReviewWorkflows() {}

    public static TieredApprovalChainReviewWorkflow newTieredApprovalChainReviewWorkflow(TieredApprovalChainReviewStore store, Clock clock) {
        return new TieredApprovalChainReviewWorkflow(
                store,
                TieredApprovalChainReviewRules.defaultTieredApprovalChainReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
