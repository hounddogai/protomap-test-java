package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingPeriodCloseClaimEngines {
    private PendingPeriodCloseClaimEngines() {}

    public static PendingPeriodCloseClaimEngine defaultPendingPeriodCloseClaimEngine(Registry flags) {
        return new PendingPeriodCloseClaimEngine(
                new ArrayList<>(List.of(
                        new PercentPendingPeriodCloseClaimAdjuster(7.8),
                        new PendingPeriodCloseClaimApprovalLimitOffsetAdjuster(1.92),
                        new MinimumPendingPeriodCloseClaimAdjuster(5.2),
                        new TitlePendingPeriodCloseClaimAdjuster(
                                new HashMap<>(Map.of("retail", 1.21, "west", 1.24, "south", 0.88))),
                        new FlaggedPendingPeriodCloseClaimAdjuster(flags, "pending-period-close-claim-tiered", -5.1),
                        new CapPendingPeriodCloseClaimAdjuster(7559.0))),
                new ArrayList<>(),
                1.0,
                62281.2);
    }
}
