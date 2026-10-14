package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ApprovalChainPreferenceWorkflows {
    private ApprovalChainPreferenceWorkflows() {}

    public static ApprovalChainPreferenceService newApprovalChainPreferenceService(ApprovalChainPreferenceStore store, Clock clock) {
        return new ApprovalChainPreferenceService(
                store,
                ApprovalChainPreferenceRules.defaultApprovalChainPreferenceValidator(),
                clock,
                new ArrayList<>());
    }
}
