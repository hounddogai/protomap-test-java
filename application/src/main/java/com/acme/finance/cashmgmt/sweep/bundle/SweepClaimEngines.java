package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.ArrayList;
import java.util.List;

public final class SweepClaimEngines {
    private SweepClaimEngines() {}

    public static SweepClaimEngine defaultSweepClaimEngine() {
        return new SweepClaimEngine(
                new ArrayList<>(List.of(
                        new CapSweepClaimAdjuster(15746.0),
                        new MinimumSweepClaimAdjuster(12.1),
                        new SweepClaimCeilingOffsetAdjuster(0.58))),
                new ArrayList<>(),
                1.7,
                25752.8);
    }
}
