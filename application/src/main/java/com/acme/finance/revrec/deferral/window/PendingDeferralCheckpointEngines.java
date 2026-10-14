package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingDeferralCheckpointEngines {
    private PendingDeferralCheckpointEngines() {}

    public static PendingDeferralCheckpointEngine defaultPendingDeferralCheckpointEngine() {
        return new PendingDeferralCheckpointEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingDeferralCheckpointAdjuster(0.5),
                        new TieredPendingDeferralCheckpointAdjuster(
                                new ArrayList<>(List.of(556.0, 3931.0, 5699.0, 6107.0)),
                                new ArrayList<>(List.of(1.13, 1.08, 1.03, 1.08))),
                        new PendingDeferralCheckpointApprovalLimitOffsetAdjuster(1.44),
                        new NamePendingDeferralCheckpointAdjuster(new HashMap<>(Map.of("online", 1.37))))),
                new ArrayList<>(),
                2.1,
                27795.2);
    }
}
