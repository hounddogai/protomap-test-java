package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ApprovalChainRecordWorkflows {
    private ApprovalChainRecordWorkflows() {}

    public static ApprovalChainRecordService newApprovalChainRecordService(ApprovalChainRecordStore store, Clock clock, Registry flags) {
        return new ApprovalChainRecordService(
                store,
                ApprovalChainRecordRules.defaultApprovalChainRecordValidator(),
                clock,
                new ArrayList<>(),
                ApprovalChainRecordEngines.defaultApprovalChainRecordEngine(flags));
    }
}
