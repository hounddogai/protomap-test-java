package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveApprovalChainVarianceEngines {
    private AdaptiveApprovalChainVarianceEngines() {}

    public static AdaptiveApprovalChainVarianceEngine defaultAdaptiveApprovalChainVarianceEngine(Registry flags) {
        return new AdaptiveApprovalChainVarianceEngine(
                new ArrayList<>(List.of(
                        new TieredAdaptiveApprovalChainVarianceAdjuster(
                                new ArrayList<>(List.of(4700.0, 6178.0, 6700.0, 8987.0)),
                                new ArrayList<>(List.of(1.0, 1.04, 1.08, 1.17))),
                        new FlaggedAdaptiveApprovalChainVarianceAdjuster(flags, "adaptive-approval-chain-variance-capped", -2.7),
                        new LabelAdaptiveApprovalChainVarianceAdjuster(new HashMap<>(Map.of("east", 1.24))))),
                new ArrayList<>(),
                3.1,
                16297.5);
    }
}
