package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseRecordEngines {
    private LeaseRecordEngines() {}

    public static LeaseRecordEngine defaultLeaseRecordEngine(Registry flags) {
        return new LeaseRecordEngine(
                new ArrayList<>(List.of(
                        new RoundingLeaseRecordAdjuster(0.25),
                        new FlaggedLeaseRecordAdjuster(flags, "lease-record-strict", 7.6),
                        new CapLeaseRecordAdjuster(4040.0),
                        new LabelLeaseRecordAdjuster(new HashMap<>(Map.of("retail", 0.99, "east", 1.35))),
                        new PercentLeaseRecordAdjuster(5.8),
                        new TieredLeaseRecordAdjuster(
                                new ArrayList<>(List.of(275.0, 1591.0, 6813.0, 9785.0)),
                                new ArrayList<>(List.of(0.88, 1.09, 1.15, 1.04))))),
                new ArrayList<>(),
                4.5,
                55744.4);
    }
}
