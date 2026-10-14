package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredPeriodCloseAuditEngines {
    private TieredPeriodCloseAuditEngines() {}

    public static TieredPeriodCloseAuditEngine defaultTieredPeriodCloseAuditEngine(Registry flags) {
        return new TieredPeriodCloseAuditEngine(
                new ArrayList<>(List.of(
                        new FlaggedTieredPeriodCloseAuditAdjuster(flags, "tiered-period-close-audit-tiered", -5.4),
                        new RegionTieredPeriodCloseAuditAdjuster(
                                new HashMap<>(Map.of("north", 1.34, "retail", 1.35, "east", 1.3))),
                        new MinimumTieredPeriodCloseAuditAdjuster(36.5),
                        new CapTieredPeriodCloseAuditAdjuster(48000.0),
                        new PercentTieredPeriodCloseAuditAdjuster(5.4))),
                new ArrayList<>(),
                4.9,
                93486.0);
    }
}
