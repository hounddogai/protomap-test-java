package com.acme.finance.spendctl.approvalchain.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainWindowEngines {
    private ApprovalChainWindowEngines() {}

    public static ApprovalChainWindowEngine defaultApprovalChainWindowEngine() {
        return new ApprovalChainWindowEngine(
                new ArrayList<>(List.of(
                        new RoundingApprovalChainWindowAdjuster(0.05),
                        new PercentApprovalChainWindowAdjuster(2.3),
                        new MinimumApprovalChainWindowAdjuster(5.8),
                        new TieredApprovalChainWindowAdjuster(
                                new ArrayList<>(List.of(2378.0, 3074.0, 5574.0, 7423.0)),
                                new ArrayList<>(List.of(1.09, 1.0, 0.9, 1.08))),
                        new CapApprovalChainWindowAdjuster(33907.0),
                        new CountryApprovalChainWindowAdjuster(new HashMap<>(Map.of("west", 1.15))))),
                new ArrayList<>(),
                0.0,
                7043.5);
    }
}
