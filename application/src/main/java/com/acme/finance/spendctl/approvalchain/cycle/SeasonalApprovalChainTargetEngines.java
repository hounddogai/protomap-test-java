package com.acme.finance.spendctl.approvalchain.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalApprovalChainTargetEngines {
    private SeasonalApprovalChainTargetEngines() {}

    public static SeasonalApprovalChainTargetEngine defaultSeasonalApprovalChainTargetEngine(Registry flags) {
        return new SeasonalApprovalChainTargetEngine(
                new ArrayList<>(List.of(
                        new SeasonalApprovalChainTargetApprovalLimitOffsetAdjuster(0.05),
                        new PercentSeasonalApprovalChainTargetAdjuster(9.6),
                        new MinimumSeasonalApprovalChainTargetAdjuster(41.7),
                        new TieredSeasonalApprovalChainTargetAdjuster(
                                new ArrayList<>(List.of(1055.0, 9072.0, 9831.0)),
                                new ArrayList<>(List.of(1.03, 0.94, 0.89))),
                        new RoundingSeasonalApprovalChainTargetAdjuster(1.0),
                        new FlaggedSeasonalApprovalChainTargetAdjuster(flags, "seasonal-approval-chain-target-manual", -7.2))),
                new ArrayList<>(),
                0.6,
                50026.1);
    }
}
