package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalApprovalChainProfileEngines {
    private GlobalApprovalChainProfileEngines() {}

    public static GlobalApprovalChainProfileEngine defaultGlobalApprovalChainProfileEngine(Registry flags) {
        return new GlobalApprovalChainProfileEngine(
                new ArrayList<>(List.of(
                        new TitleGlobalApprovalChainProfileAdjuster(
                                new HashMap<>(Map.of("east", 0.96, "west", 1.04, "central", 1.11))),
                        new TieredGlobalApprovalChainProfileAdjuster(
                                new ArrayList<>(List.of(522.0, 6937.0)),
                                new ArrayList<>(List.of(1.17, 1.12))),
                        new MinimumGlobalApprovalChainProfileAdjuster(24.2),
                        new PercentGlobalApprovalChainProfileAdjuster(5.3),
                        new FlaggedGlobalApprovalChainProfileAdjuster(flags, "global-approval-chain-profile-global", -3.7),
                        new CapGlobalApprovalChainProfileAdjuster(24997.0))),
                new ArrayList<>(),
                1.5,
                27627.0);
    }
}
