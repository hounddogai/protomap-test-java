package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainRequestEngines {
    private ApprovalChainRequestEngines() {}

    public static ApprovalChainRequestEngine defaultApprovalChainRequestEngine(Registry flags) {
        return new ApprovalChainRequestEngine(
                new ArrayList<>(List.of(
                        new FlaggedApprovalChainRequestAdjuster(flags, "approval-chain-request-capped", 4.7),
                        new CapApprovalChainRequestAdjuster(35555.0),
                        new TieredApprovalChainRequestAdjuster(
                                new ArrayList<>(List.of(2505.0, 7592.0)),
                                new ArrayList<>(List.of(0.94, 1.16))),
                        new ApprovalChainRequestMarginOffsetAdjuster(1.92))),
                new ArrayList<>(),
                3.4,
                82950.8);
    }
}
