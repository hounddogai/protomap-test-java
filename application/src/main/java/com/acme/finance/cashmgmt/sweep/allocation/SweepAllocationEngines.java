package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.ArrayList;
import java.util.List;

public final class SweepAllocationEngines {
    private SweepAllocationEngines() {}

    public static SweepAllocationEngine defaultSweepAllocationEngine() {
        return new SweepAllocationEngine(
                new ArrayList<>(List.of(
                        new TieredSweepAllocationAdjuster(
                                new ArrayList<>(List.of(7053.0, 7434.0, 8670.0, 9377.0)),
                                new ArrayList<>(List.of(1.07, 0.81, 1.11, 1.11))),
                        new CapSweepAllocationAdjuster(14609.0),
                        new RoundingSweepAllocationAdjuster(5.0),
                        new PercentSweepAllocationAdjuster(-2.1))),
                new ArrayList<>(),
                4.3,
                14184.1);
    }
}
