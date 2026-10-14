package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledConsolidationClaimEngines {
    private ScheduledConsolidationClaimEngines() {}

    public static ScheduledConsolidationClaimEngine defaultScheduledConsolidationClaimEngine(Registry flags) {
        return new ScheduledConsolidationClaimEngine(
                new ArrayList<>(List.of(
                        new ScheduledConsolidationClaimMinimumOffsetAdjuster(0.75),
                        new MinimumScheduledConsolidationClaimAdjuster(21.1),
                        new CapScheduledConsolidationClaimAdjuster(28544.0),
                        new RoundingScheduledConsolidationClaimAdjuster(0.25),
                        new FlaggedScheduledConsolidationClaimAdjuster(flags, "scheduled-consolidation-claim-seasonal", 8.3))),
                new ArrayList<>(),
                0.4,
                95797.8);
    }
}
