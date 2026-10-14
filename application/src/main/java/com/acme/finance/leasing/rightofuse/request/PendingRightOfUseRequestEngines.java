package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingRightOfUseRequestEngines {
    private PendingRightOfUseRequestEngines() {}

    public static PendingRightOfUseRequestEngine defaultPendingRightOfUseRequestEngine() {
        return new PendingRightOfUseRequestEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingRightOfUseRequestAdjuster(41.1),
                        new TieredPendingRightOfUseRequestAdjuster(
                                new ArrayList<>(List.of(2097.0, 5850.0, 6656.0)),
                                new ArrayList<>(List.of(0.84, 0.83, 0.91))),
                        new PercentPendingRightOfUseRequestAdjuster(-3.2),
                        new TitlePendingRightOfUseRequestAdjuster(new HashMap<>(Map.of("online", 1.4))),
                        new RoundingPendingRightOfUseRequestAdjuster(5.0),
                        new PendingRightOfUseRequestEndsAtOffsetAdjuster(1.81))),
                new ArrayList<>(),
                1.8,
                26497.5);
    }
}
