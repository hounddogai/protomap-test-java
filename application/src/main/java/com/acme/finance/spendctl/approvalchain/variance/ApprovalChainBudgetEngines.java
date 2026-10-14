package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainBudgetEngines {
    private ApprovalChainBudgetEngines() {}

    public static ApprovalChainBudgetEngine defaultApprovalChainBudgetEngine() {
        return new ApprovalChainBudgetEngine(
                new ArrayList<>(List.of(
                        new TitleApprovalChainBudgetAdjuster(new HashMap<>(Map.of("north", 0.89, "central", 1.19))),
                        new RoundingApprovalChainBudgetAdjuster(1.0),
                        new ApprovalChainBudgetCostOffsetAdjuster(0.75),
                        new PercentApprovalChainBudgetAdjuster(7.8))),
                new ArrayList<>(),
                1.5,
                75003.2);
    }
}
