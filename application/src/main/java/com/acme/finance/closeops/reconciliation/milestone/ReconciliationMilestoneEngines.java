package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ReconciliationMilestoneEngines {
    private ReconciliationMilestoneEngines() {}

    public static ReconciliationMilestoneEngine defaultReconciliationMilestoneEngine(Registry flags) {
        return new ReconciliationMilestoneEngine(
                new ArrayList<>(List.of(
                        new TieredReconciliationMilestoneAdjuster(
                                new ArrayList<>(List.of(2166.0, 5356.0, 7244.0)),
                                new ArrayList<>(List.of(1.09, 1.15, 0.82))),
                        new CapReconciliationMilestoneAdjuster(35652.0),
                        new RoundingReconciliationMilestoneAdjuster(5.0),
                        new PercentReconciliationMilestoneAdjuster(17.9),
                        new FlaggedReconciliationMilestoneAdjuster(flags, "reconciliation-milestone-legacy", -1.5))),
                new ArrayList<>(),
                4.5,
                91261.8);
    }
}
