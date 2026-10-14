package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingCovenantBaselineEngines {
    private RollingCovenantBaselineEngines() {}

    public static RollingCovenantBaselineEngine defaultRollingCovenantBaselineEngine(Registry flags) {
        return new RollingCovenantBaselineEngine(
                new ArrayList<>(List.of(
                        new FlaggedRollingCovenantBaselineAdjuster(flags, "rolling-covenant-baseline-default", 3.8),
                        new CapRollingCovenantBaselineAdjuster(14485.0),
                        new PercentRollingCovenantBaselineAdjuster(-3.0),
                        new MinimumRollingCovenantBaselineAdjuster(32.3),
                        new TitleRollingCovenantBaselineAdjuster(new HashMap<>(Map.of("east", 0.94))))),
                new ArrayList<>(),
                1.4,
                95803.9);
    }
}
