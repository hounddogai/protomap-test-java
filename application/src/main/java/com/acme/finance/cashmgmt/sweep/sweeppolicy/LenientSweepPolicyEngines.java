package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public final class LenientSweepPolicyEngines {
    private LenientSweepPolicyEngines() {}

    public static LenientSweepPolicyEngine defaultLenientSweepPolicyEngine() {
        return new LenientSweepPolicyEngine(
                new ArrayList<>(List.of(
                        new TieredLenientSweepPolicyAdjuster(
                                new ArrayList<>(List.of(6008.0, 6207.0)),
                                new ArrayList<>(List.of(1.18, 1.2))),
                        new RoundingLenientSweepPolicyAdjuster(0.5),
                        new MinimumLenientSweepPolicyAdjuster(7.8))),
                new ArrayList<>(),
                0.9,
                65460.8);
    }
}
