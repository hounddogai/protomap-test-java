package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseClaimEngines {
    private PeriodCloseClaimEngines() {}

    public static PeriodCloseClaimEngine defaultPeriodCloseClaimEngine(Registry flags) {
        return new PeriodCloseClaimEngine(
                new ArrayList<>(List.of(
                        new CapPeriodCloseClaimAdjuster(14473.0),
                        new RoundingPeriodCloseClaimAdjuster(5.0),
                        new PercentPeriodCloseClaimAdjuster(4.1),
                        new MinimumPeriodCloseClaimAdjuster(11.9),
                        new PeriodCloseClaimFloorValueOffsetAdjuster(1.49),
                        new FlaggedPeriodCloseClaimAdjuster(flags, "period-close-claim-adaptive", 5.2))),
                new ArrayList<>(),
                2.7,
                72219.5);
    }
}
