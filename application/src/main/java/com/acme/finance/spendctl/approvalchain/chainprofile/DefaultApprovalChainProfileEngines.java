package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultApprovalChainProfileEngines {
    private DefaultApprovalChainProfileEngines() {}

    public static DefaultApprovalChainProfileEngine defaultDefaultApprovalChainProfileEngine(Registry flags) {
        return new DefaultApprovalChainProfileEngine(
                new ArrayList<>(List.of(
                        new FlaggedDefaultApprovalChainProfileAdjuster(flags, "default-approval-chain-profile-rolling", -0.9),
                        new MinimumDefaultApprovalChainProfileAdjuster(33.6),
                        new CountryDefaultApprovalChainProfileAdjuster(
                                new HashMap<>(Map.of("east", 0.73, "central", 0.94, "south", 1.02))),
                        new PercentDefaultApprovalChainProfileAdjuster(24.3),
                        new RoundingDefaultApprovalChainProfileAdjuster(0.25),
                        new DefaultApprovalChainProfileGraceDaysOffsetAdjuster(1.68))),
                new ArrayList<>(),
                3.1,
                79919.8);
    }
}
