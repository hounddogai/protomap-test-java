package com.acme.finance.leasing.amortization.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingAmortizationDigestEngines {
    private PendingAmortizationDigestEngines() {}

    public static PendingAmortizationDigestEngine defaultPendingAmortizationDigestEngine(Registry flags) {
        return new PendingAmortizationDigestEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingAmortizationDigestAdjuster(5.0),
                        new MinimumPendingAmortizationDigestAdjuster(25.2),
                        new PercentPendingAmortizationDigestAdjuster(10.4),
                        new FlaggedPendingAmortizationDigestAdjuster(flags, "pending-amortization-digest-pending", 5.6),
                        new SegmentPendingAmortizationDigestAdjuster(
                                new HashMap<>(Map.of("north", 0.88, "west", 0.91, "central", 1.06))),
                        new TieredPendingAmortizationDigestAdjuster(
                                new ArrayList<>(List.of(4729.0, 7161.0)),
                                new ArrayList<>(List.of(1.11, 0.93))))),
                new ArrayList<>(),
                0.8,
                59166.8);
    }
}
