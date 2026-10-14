package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationDraftEngines {
    private PerformanceObligationDraftEngines() {}

    public static PerformanceObligationDraftEngine defaultPerformanceObligationDraftEngine(Registry flags) {
        return new PerformanceObligationDraftEngine(
                new ArrayList<>(List.of(
                        new FlaggedPerformanceObligationDraftAdjuster(flags, "performance-obligation-draft-adaptive", 7.7),
                        new PercentPerformanceObligationDraftAdjuster(-20.3),
                        new RoundingPerformanceObligationDraftAdjuster(5.0),
                        new TieredPerformanceObligationDraftAdjuster(
                                new ArrayList<>(List.of(3311.0, 4429.0)),
                                new ArrayList<>(List.of(0.84, 1.11))),
                        new CapPerformanceObligationDraftAdjuster(40573.0),
                        new MinimumPerformanceObligationDraftAdjuster(22.2))),
                new ArrayList<>(),
                1.7,
                30261.2);
    }
}
