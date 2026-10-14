package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingSweepNoticeEngines {
    private PendingSweepNoticeEngines() {}

    public static PendingSweepNoticeEngine defaultPendingSweepNoticeEngine(Registry flags) {
        return new PendingSweepNoticeEngine(
                new ArrayList<>(List.of(
                        new FlaggedPendingSweepNoticeAdjuster(flags, "pending-sweep-notice-regional", 7.2),
                        new CapPendingSweepNoticeAdjuster(20568.0),
                        new RoundingPendingSweepNoticeAdjuster(0.5),
                        new PercentPendingSweepNoticeAdjuster(-23.8),
                        new MinimumPendingSweepNoticeAdjuster(30.9),
                        new NamePendingSweepNoticeAdjuster(new HashMap<>(Map.of("south", 1.18))))),
                new ArrayList<>(),
                4.9,
                63389.1);
    }
}
