package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationAuditEngines {
    private PerformanceObligationAuditEngines() {}

    public static PerformanceObligationAuditEngine defaultPerformanceObligationAuditEngine(Registry flags) {
        return new PerformanceObligationAuditEngine(
                new ArrayList<>(List.of(
                        new FlaggedPerformanceObligationAuditAdjuster(flags, "performance-obligation-audit-tiered", -4.3),
                        new CapPerformanceObligationAuditAdjuster(2805.0),
                        new RoundingPerformanceObligationAuditAdjuster(1.0),
                        new TieredPerformanceObligationAuditAdjuster(
                                new ArrayList<>(List.of(26.0, 115.0, 6109.0, 7398.0)),
                                new ArrayList<>(List.of(1.1, 1.08, 0.8, 0.96))),
                        new MinimumPerformanceObligationAuditAdjuster(12.3))),
                new ArrayList<>(),
                3.9,
                80488.7);
    }
}
