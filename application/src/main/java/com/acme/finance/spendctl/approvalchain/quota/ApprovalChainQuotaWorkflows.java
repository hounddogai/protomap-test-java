package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ApprovalChainQuotaWorkflows {
    private ApprovalChainQuotaWorkflows() {}

    public static ApprovalChainQuotaService newApprovalChainQuotaService(ApprovalChainQuotaStore store, Clock clock) {
        return new ApprovalChainQuotaService(
                store,
                ApprovalChainQuotaRules.defaultApprovalChainQuotaValidator(),
                clock,
                new ArrayList<>());
    }
}
