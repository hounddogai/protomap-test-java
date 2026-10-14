package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictApprovalChainSummaryWorkflows {
    private StrictApprovalChainSummaryWorkflows() {}

    public static StrictApprovalChainSummaryService newStrictApprovalChainSummaryService(StrictApprovalChainSummaryStore store, Clock clock) {
        return new StrictApprovalChainSummaryService(
                store,
                StrictApprovalChainSummaryRules.defaultStrictApprovalChainSummaryValidator(),
                clock,
                new ArrayList<>(),
                StrictApprovalChainSummaryEngines.defaultStrictApprovalChainSummaryEngine());
    }
}
