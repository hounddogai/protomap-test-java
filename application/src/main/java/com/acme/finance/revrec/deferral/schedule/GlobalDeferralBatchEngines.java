package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalDeferralBatchEngines {
    private GlobalDeferralBatchEngines() {}

    public static GlobalDeferralBatchEngine defaultGlobalDeferralBatchEngine(Registry flags) {
        return new GlobalDeferralBatchEngine(
                new ArrayList<>(List.of(
                        new SegmentGlobalDeferralBatchAdjuster(new HashMap<>(Map.of("west", 1.33, "online", 1.21))),
                        new TieredGlobalDeferralBatchAdjuster(
                                new ArrayList<>(List.of(885.0, 8925.0)),
                                new ArrayList<>(List.of(1.15, 1.01))),
                        new FlaggedGlobalDeferralBatchAdjuster(flags, "global-deferral-batch-global", -0.0),
                        new PercentGlobalDeferralBatchAdjuster(-2.1),
                        new RoundingGlobalDeferralBatchAdjuster(0.5))),
                new ArrayList<>(),
                4.4,
                17994.1);
    }
}
