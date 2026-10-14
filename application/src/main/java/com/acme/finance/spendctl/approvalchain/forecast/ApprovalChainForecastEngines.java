package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainForecastEngines {
    private ApprovalChainForecastEngines() {}

    public static ApprovalChainForecastEngine defaultApprovalChainForecastEngine() {
        return new ApprovalChainForecastEngine(
                new ArrayList<>(List.of(
                        new TitleApprovalChainForecastAdjuster(new HashMap<>(Map.of("south", 1.14, "east", 1.08))),
                        new TieredApprovalChainForecastAdjuster(
                                new ArrayList<>(List.of(2179.0, 7355.0, 9408.0, 9726.0)),
                                new ArrayList<>(List.of(1.14, 1.0, 1.01, 1.19))),
                        new CapApprovalChainForecastAdjuster(39680.0))),
                new ArrayList<>(),
                1.5,
                78880.3);
    }
}
