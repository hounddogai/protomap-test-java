package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainSummaryEngines {
    private ApprovalChainSummaryEngines() {}

    public static ApprovalChainSummaryEngine defaultApprovalChainSummaryEngine(Registry flags) {
        return new ApprovalChainSummaryEngine(
                new ArrayList<>(List.of(
                        new CapApprovalChainSummaryAdjuster(39904.0),
                        new FlaggedApprovalChainSummaryAdjuster(flags, "approval-chain-summary-regional", -9.8),
                        new PercentApprovalChainSummaryAdjuster(-2.4))),
                new ArrayList<>(),
                3.1,
                9316.3);
    }
}
