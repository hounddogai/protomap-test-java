package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationOverrideEngines {
    private PerformanceObligationOverrideEngines() {}

    public static PerformanceObligationOverrideEngine defaultPerformanceObligationOverrideEngine(Registry flags) {
        return new PerformanceObligationOverrideEngine(
                new ArrayList<>(List.of(
                        new FlaggedPerformanceObligationOverrideAdjuster(
                                flags,
                                "performance-obligation-override-scheduled",
                                5.8),
                        new CapPerformanceObligationOverrideAdjuster(3485.0),
                        new RegionPerformanceObligationOverrideAdjuster(
                                new HashMap<>(Map.of("east", 1.25, "central", 0.72, "online", 1.06))),
                        new PercentPerformanceObligationOverrideAdjuster(-18.6),
                        new MinimumPerformanceObligationOverrideAdjuster(43.1))),
                new ArrayList<>(),
                0.4,
                58197.9);
    }
}
