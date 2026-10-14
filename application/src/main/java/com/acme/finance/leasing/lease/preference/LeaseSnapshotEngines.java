package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseSnapshotEngines {
    private LeaseSnapshotEngines() {}

    public static LeaseSnapshotEngine defaultLeaseSnapshotEngine(Registry flags) {
        return new LeaseSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedLeaseSnapshotAdjuster(flags, "lease-snapshot-seasonal", 2.1),
                        new RoundingLeaseSnapshotAdjuster(0.25),
                        new CapLeaseSnapshotAdjuster(34054.0),
                        new NameLeaseSnapshotAdjuster(new HashMap<>(Map.of("east", 1.13))))),
                new ArrayList<>(),
                2.5,
                50473.6);
    }
}
