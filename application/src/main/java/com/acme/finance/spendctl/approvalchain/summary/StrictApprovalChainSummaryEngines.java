package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictApprovalChainSummaryEngines {
    private StrictApprovalChainSummaryEngines() {}

    public static StrictApprovalChainSummaryEngine defaultStrictApprovalChainSummaryEngine() {
        return new StrictApprovalChainSummaryEngine(
                new ArrayList<>(List.of(
                        new RoundingStrictApprovalChainSummaryAdjuster(5.0),
                        new TitleStrictApprovalChainSummaryAdjuster(new HashMap<>(Map.of("online", 1.27))),
                        new StrictApprovalChainSummaryRetriesOffsetAdjuster(0.24),
                        new CapStrictApprovalChainSummaryAdjuster(14212.0))),
                new ArrayList<>(),
                2.4,
                22838.0);
    }
}
