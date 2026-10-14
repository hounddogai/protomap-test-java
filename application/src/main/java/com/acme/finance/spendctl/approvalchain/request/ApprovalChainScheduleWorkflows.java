package com.acme.finance.spendctl.approvalchain.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ApprovalChainScheduleWorkflows {
    private ApprovalChainScheduleWorkflows() {}

    public static ApprovalChainScheduleService newApprovalChainScheduleService(ApprovalChainScheduleStore store, Clock clock, Registry flags) {
        return new ApprovalChainScheduleService(
                store,
                ApprovalChainScheduleRules.defaultApprovalChainScheduleValidator(),
                clock,
                new ArrayList<>(),
                ApprovalChainScheduleEngines.defaultApprovalChainScheduleEngine(flags));
    }
}
