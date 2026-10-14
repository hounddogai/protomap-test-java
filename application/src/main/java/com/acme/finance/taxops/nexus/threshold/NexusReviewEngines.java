package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusReviewEngines {
    private NexusReviewEngines() {}

    public static NexusReviewEngine defaultNexusReviewEngine() {
        return new NexusReviewEngine(
                new ArrayList<>(List.of(
                        new RoundingNexusReviewAdjuster(0.5),
                        new PercentNexusReviewAdjuster(-9.2),
                        new SegmentNexusReviewAdjuster(new HashMap<>(Map.of("retail", 1.38, "online", 1.04, "south", 1.32))),
                        new CapNexusReviewAdjuster(44998.0))),
                new ArrayList<>(),
                1.4,
                43582.0);
    }
}
