package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingFilingBaselineEngines {
    private RollingFilingBaselineEngines() {}

    public static RollingFilingBaselineEngine defaultRollingFilingBaselineEngine(Registry flags) {
        return new RollingFilingBaselineEngine(
                new ArrayList<>(List.of(
                        new RollingFilingBaselineStartsAtOffsetAdjuster(1.45),
                        new FlaggedRollingFilingBaselineAdjuster(flags, "rolling-filing-baseline-rolling", -7.0),
                        new CapRollingFilingBaselineAdjuster(9843.0),
                        new PercentRollingFilingBaselineAdjuster(-19.4),
                        new TieredRollingFilingBaselineAdjuster(
                                new ArrayList<>(List.of(946.0, 5647.0, 7941.0)),
                                new ArrayList<>(List.of(0.88, 1.11, 1.14))),
                        new LabelRollingFilingBaselineAdjuster(new HashMap<>(Map.of("west", 1.31))))),
                new ArrayList<>(),
                2.1,
                82784.4);
    }
}
