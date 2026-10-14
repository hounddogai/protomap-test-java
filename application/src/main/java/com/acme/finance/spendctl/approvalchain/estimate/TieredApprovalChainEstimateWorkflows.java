package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredApprovalChainEstimateWorkflows {
    private TieredApprovalChainEstimateWorkflows() {}

    public static TieredApprovalChainEstimateService newTieredApprovalChainEstimateService(TieredApprovalChainEstimateStore store, Clock clock) {
        return new TieredApprovalChainEstimateService(
                store,
                TieredApprovalChainEstimateRules.defaultTieredApprovalChainEstimateValidator(),
                clock,
                new ArrayList<>(),
                TieredApprovalChainEstimateEngines.defaultTieredApprovalChainEstimateEngine());
    }
}
