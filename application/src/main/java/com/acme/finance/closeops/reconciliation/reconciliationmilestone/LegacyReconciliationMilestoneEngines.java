package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyReconciliationMilestoneEngines {
    private LegacyReconciliationMilestoneEngines() {}

    public static LegacyReconciliationMilestoneEngine defaultLegacyReconciliationMilestoneEngine(Registry flags) {
        return new LegacyReconciliationMilestoneEngine(
                new ArrayList<>(List.of(
                        new MinimumLegacyReconciliationMilestoneAdjuster(31.5),
                        new FlaggedLegacyReconciliationMilestoneAdjuster(flags, "legacy-reconciliation-milestone-seasonal", 8.0),
                        new PercentLegacyReconciliationMilestoneAdjuster(12.7),
                        new TieredLegacyReconciliationMilestoneAdjuster(
                                new ArrayList<>(List.of(4893.0, 9032.0)),
                                new ArrayList<>(List.of(0.86, 0.87))))),
                new ArrayList<>(),
                0.8,
                49908.8);
    }
}
