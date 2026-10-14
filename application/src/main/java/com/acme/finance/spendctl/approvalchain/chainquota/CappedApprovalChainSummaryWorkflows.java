package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedApprovalChainSummaryWorkflows {
    private CappedApprovalChainSummaryWorkflows() {}

    public static CappedApprovalChainSummaryDesk newCappedApprovalChainSummaryDesk(CappedApprovalChainSummaryStore store, Clock clock) {
        return new CappedApprovalChainSummaryDesk(
                store,
                CappedApprovalChainSummaryRules.defaultCappedApprovalChainSummaryValidator(),
                clock,
                new ArrayList<>());
    }
}
