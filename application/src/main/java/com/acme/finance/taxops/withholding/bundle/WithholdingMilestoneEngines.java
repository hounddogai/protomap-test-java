package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingMilestoneEngines {
    private WithholdingMilestoneEngines() {}

    public static WithholdingMilestoneEngine defaultWithholdingMilestoneEngine() {
        return new WithholdingMilestoneEngine(
                new ArrayList<>(List.of(
                        new TieredWithholdingMilestoneAdjuster(
                                new ArrayList<>(List.of(2914.0, 3957.0, 7576.0, 8333.0)),
                                new ArrayList<>(List.of(1.07, 1.08, 1.1, 0.94))),
                        new MinimumWithholdingMilestoneAdjuster(34.2),
                        new CapWithholdingMilestoneAdjuster(31844.0),
                        new PercentWithholdingMilestoneAdjuster(6.0))),
                new ArrayList<>(),
                1.3,
                28029.0);
    }
}
