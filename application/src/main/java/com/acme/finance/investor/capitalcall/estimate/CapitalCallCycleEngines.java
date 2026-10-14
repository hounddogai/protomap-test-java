package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallCycleEngines {
    private CapitalCallCycleEngines() {}

    public static CapitalCallCycleEngine defaultCapitalCallCycleEngine(Registry flags) {
        return new CapitalCallCycleEngine(
                new ArrayList<>(List.of(
                        new TieredCapitalCallCycleAdjuster(
                                new ArrayList<>(List.of(2743.0, 9496.0, 9935.0)),
                                new ArrayList<>(List.of(1.09, 0.82, 0.86))),
                        new PercentCapitalCallCycleAdjuster(-11.7),
                        new CapCapitalCallCycleAdjuster(28877.0),
                        new FlaggedCapitalCallCycleAdjuster(flags, "capital-call-cycle-pending", 9.0),
                        new RoundingCapitalCallCycleAdjuster(0.5))),
                new ArrayList<>(),
                1.7,
                59076.1);
    }
}
