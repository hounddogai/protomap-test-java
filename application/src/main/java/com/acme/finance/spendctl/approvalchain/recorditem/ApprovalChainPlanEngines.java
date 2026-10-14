package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainPlanEngines {
    private ApprovalChainPlanEngines() {}

    public static ApprovalChainPlanEngine defaultApprovalChainPlanEngine() {
        return new ApprovalChainPlanEngine(
                new ArrayList<>(List.of(
                        new PercentApprovalChainPlanAdjuster(6.2),
                        new RoundingApprovalChainPlanAdjuster(0.05),
                        new ApprovalChainPlanAttemptsOffsetAdjuster(0.72))),
                new ArrayList<>(),
                0.9,
                78431.9);
    }
}
