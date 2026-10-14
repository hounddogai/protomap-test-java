package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public final class LeaseBatchEngines {
    private LeaseBatchEngines() {}

    public static LeaseBatchEngine defaultLeaseBatchEngine() {
        return new LeaseBatchEngine(
                new ArrayList<>(List.of(
                        new TieredLeaseBatchAdjuster(
                                new ArrayList<>(List.of(288.0, 5983.0)),
                                new ArrayList<>(List.of(1.0, 1.15))),
                        new MinimumLeaseBatchAdjuster(39.3),
                        new CapLeaseBatchAdjuster(21935.0))),
                new ArrayList<>(),
                1.8,
                71084.2);
    }
}
