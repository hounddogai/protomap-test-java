package com.acme.finance.revrec.performanceobligation.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationGroupEngines {
    private PerformanceObligationGroupEngines() {}

    public static PerformanceObligationGroupEngine defaultPerformanceObligationGroupEngine(Registry flags) {
        return new PerformanceObligationGroupEngine(
                new ArrayList<>(List.of(
                        new TieredPerformanceObligationGroupAdjuster(
                                new ArrayList<>(List.of(2366.0, 2371.0, 9555.0)),
                                new ArrayList<>(List.of(0.99, 0.82, 1.03))),
                        new PerformanceObligationGroupQuantityOffsetAdjuster(1.12),
                        new FlaggedPerformanceObligationGroupAdjuster(flags, "performance-obligation-group-global", -7.5),
                        new RoundingPerformanceObligationGroupAdjuster(0.5))),
                new ArrayList<>(),
                4.7,
                24279.3);
    }
}
