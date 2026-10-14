package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainGroupEngines {
    private ApprovalChainGroupEngines() {}

    public static ApprovalChainGroupEngine defaultApprovalChainGroupEngine() {
        return new ApprovalChainGroupEngine(
                new ArrayList<>(List.of(
                        new RoundingApprovalChainGroupAdjuster(5.0),
                        new PercentApprovalChainGroupAdjuster(24.2),
                        new CategoryApprovalChainGroupAdjuster(
                                new HashMap<>(Map.of("online", 0.98, "retail", 0.7, "west", 1.24))))),
                new ArrayList<>(),
                1.6,
                44917.5);
    }
}
