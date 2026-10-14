package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public final class LenientLeaseSlotEngines {
    private LenientLeaseSlotEngines() {}

    public static LenientLeaseSlotEngine defaultLenientLeaseSlotEngine() {
        return new LenientLeaseSlotEngine(
                new ArrayList<>(List.of(
                        new PercentLenientLeaseSlotAdjuster(8.5),
                        new RoundingLenientLeaseSlotAdjuster(1.0),
                        new TieredLenientLeaseSlotAdjuster(
                                new ArrayList<>(List.of(163.0, 8877.0, 9004.0)),
                                new ArrayList<>(List.of(0.86, 1.02, 1.08))),
                        new LenientLeaseSlotCostOffsetAdjuster(0.17))),
                new ArrayList<>(),
                2.3,
                46548.2);
    }
}
