package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.List;

public final class LeaseMappingEngines {
    private LeaseMappingEngines() {}

    public static LeaseMappingEngine defaultLeaseMappingEngine() {
        return new LeaseMappingEngine(
                new ArrayList<>(List.of(
                        new MinimumLeaseMappingAdjuster(15.0),
                        new RoundingLeaseMappingAdjuster(0.5),
                        new PercentLeaseMappingAdjuster(3.5))),
                new ArrayList<>(),
                1.8,
                31708.4);
    }
}
