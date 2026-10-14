package com.acme.finance.spendctl.approvalchain.request;

import java.util.ArrayList;
import java.util.List;

public final class CappedApprovalChainRequestEngines {
    private CappedApprovalChainRequestEngines() {}

    public static CappedApprovalChainRequestEngine defaultCappedApprovalChainRequestEngine() {
        return new CappedApprovalChainRequestEngine(
                new ArrayList<>(List.of(
                        new PercentCappedApprovalChainRequestAdjuster(-22.5),
                        new CapCappedApprovalChainRequestAdjuster(47728.0),
                        new RoundingCappedApprovalChainRequestAdjuster(5.0),
                        new MinimumCappedApprovalChainRequestAdjuster(45.7),
                        new TieredCappedApprovalChainRequestAdjuster(
                                new ArrayList<>(List.of(2223.0, 8683.0, 9438.0)),
                                new ArrayList<>(List.of(0.85, 0.81, 1.08))))),
                new ArrayList<>(),
                3.4,
                16297.0);
    }
}
