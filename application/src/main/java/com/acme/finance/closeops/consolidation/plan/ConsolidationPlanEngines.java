package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ConsolidationPlanEngines {
    private ConsolidationPlanEngines() {}

    public static ConsolidationPlanEngine defaultConsolidationPlanEngine(Registry flags) {
        return new ConsolidationPlanEngine(
                new ArrayList<>(List.of(
                        new CapConsolidationPlanAdjuster(27783.0),
                        new TieredConsolidationPlanAdjuster(
                                new ArrayList<>(List.of(2253.0, 6842.0, 7050.0, 7566.0)),
                                new ArrayList<>(List.of(1.14, 1.1, 1.06, 1.16))),
                        new FlaggedConsolidationPlanAdjuster(flags, "consolidation-plan-global", -8.9))),
                new ArrayList<>(),
                3.9,
                6455.5);
    }
}
