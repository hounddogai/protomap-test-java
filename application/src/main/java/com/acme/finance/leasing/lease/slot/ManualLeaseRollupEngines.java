package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualLeaseRollupEngines {
    private ManualLeaseRollupEngines() {}

    public static ManualLeaseRollupEngine defaultManualLeaseRollupEngine() {
        return new ManualLeaseRollupEngine(
                new ArrayList<>(List.of(
                        new CapManualLeaseRollupAdjuster(36201.0),
                        new RoundingManualLeaseRollupAdjuster(5.0),
                        new TieredManualLeaseRollupAdjuster(
                                new ArrayList<>(List.of(4522.0, 5404.0)),
                                new ArrayList<>(List.of(0.98, 1.03))),
                        new CountryManualLeaseRollupAdjuster(new HashMap<>(Map.of("online", 0.87))),
                        new PercentManualLeaseRollupAdjuster(16.3),
                        new ManualLeaseRollupCostOffsetAdjuster(0.92))),
                new ArrayList<>(),
                1.3,
                62943.9);
    }
}
