package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseCheckpointEngines {
    private LeaseCheckpointEngines() {}

    public static LeaseCheckpointEngine defaultLeaseCheckpointEngine(Registry flags) {
        return new LeaseCheckpointEngine(
                new ArrayList<>(List.of(
                        new FlaggedLeaseCheckpointAdjuster(flags, "lease-checkpoint-tiered", -7.4),
                        new TieredLeaseCheckpointAdjuster(
                                new ArrayList<>(List.of(1137.0, 2905.0, 3841.0, 7006.0)),
                                new ArrayList<>(List.of(1.09, 1.11, 1.03, 1.09))),
                        new NameLeaseCheckpointAdjuster(new HashMap<>(Map.of("west", 0.73))),
                        new LeaseCheckpointAmountOffsetAdjuster(0.14),
                        new PercentLeaseCheckpointAdjuster(-22.7),
                        new MinimumLeaseCheckpointAdjuster(6.8))),
                new ArrayList<>(),
                0.5,
                36117.3);
    }
}
