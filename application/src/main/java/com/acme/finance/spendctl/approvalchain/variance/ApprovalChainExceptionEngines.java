package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainExceptionEngines {
    private ApprovalChainExceptionEngines() {}

    public static ApprovalChainExceptionEngine defaultApprovalChainExceptionEngine(Registry flags) {
        return new ApprovalChainExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedApprovalChainExceptionAdjuster(flags, "approval-chain-exception-fallback", 1.9),
                        new PercentApprovalChainExceptionAdjuster(-24.6),
                        new RoundingApprovalChainExceptionAdjuster(1.0),
                        new RegionApprovalChainExceptionAdjuster(new HashMap<>(Map.of("south", 1.27, "west", 0.72))))),
                new ArrayList<>(),
                2.0,
                79664.2);
    }
}
