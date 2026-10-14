package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyApprovalChainSegmentWorkflows {
    private LegacyApprovalChainSegmentWorkflows() {}

    public static LegacyApprovalChainSegmentService newLegacyApprovalChainSegmentService(LegacyApprovalChainSegmentStore store, Clock clock) {
        return new LegacyApprovalChainSegmentService(
                store,
                LegacyApprovalChainSegmentRules.defaultLegacyApprovalChainSegmentValidator(),
                clock,
                new ArrayList<>(),
                LegacyApprovalChainSegmentEngines.defaultLegacyApprovalChainSegmentEngine());
    }
}
