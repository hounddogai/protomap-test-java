package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public final class PrimarySweepPolicyEngines {
    private PrimarySweepPolicyEngines() {}

    public static PrimarySweepPolicyEngine defaultPrimarySweepPolicyEngine() {
        return new PrimarySweepPolicyEngine(
                new ArrayList<>(List.of(
                        new MinimumPrimarySweepPolicyAdjuster(26.4),
                        new RoundingPrimarySweepPolicyAdjuster(0.1),
                        new TieredPrimarySweepPolicyAdjuster(
                                new ArrayList<>(List.of(360.0, 5977.0, 7216.0, 7264.0)),
                                new ArrayList<>(List.of(0.96, 0.93, 0.94, 1.01))),
                        new CapPrimarySweepPolicyAdjuster(49137.0))),
                new ArrayList<>(),
                4.6,
                43633.6);
    }
}
