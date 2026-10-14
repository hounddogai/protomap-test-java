package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredApprovalChainDraftWorkflows {
    private TieredApprovalChainDraftWorkflows() {}

    public static TieredApprovalChainDraftWorkflow newTieredApprovalChainDraftWorkflow(TieredApprovalChainDraftStore store, Clock clock) {
        return new TieredApprovalChainDraftWorkflow(
                store,
                TieredApprovalChainDraftRules.defaultTieredApprovalChainDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
