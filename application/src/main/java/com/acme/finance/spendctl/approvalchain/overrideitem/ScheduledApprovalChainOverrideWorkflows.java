package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledApprovalChainOverrideWorkflows {
    private ScheduledApprovalChainOverrideWorkflows() {}

    public static ScheduledApprovalChainOverrideWorkflow newScheduledApprovalChainOverrideWorkflow(ScheduledApprovalChainOverrideStore store, Clock clock, Registry flags) {
        return new ScheduledApprovalChainOverrideWorkflow(
                store,
                ScheduledApprovalChainOverrideRules.defaultScheduledApprovalChainOverrideValidator(),
                clock,
                new ArrayList<>(),
                ScheduledApprovalChainOverrideEngines.defaultScheduledApprovalChainOverrideEngine(flags));
    }
}
