package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseMappingEngines {
    private PeriodCloseMappingEngines() {}

    public static PeriodCloseMappingEngine defaultPeriodCloseMappingEngine(Registry flags) {
        return new PeriodCloseMappingEngine(
                new ArrayList<>(List.of(
                        new PeriodCloseMappingMarginOffsetAdjuster(0.31),
                        new FlaggedPeriodCloseMappingAdjuster(flags, "period-close-mapping-global", 7.9),
                        new PercentPeriodCloseMappingAdjuster(2.8))),
                new ArrayList<>(),
                0.5,
                82123.3);
    }
}
