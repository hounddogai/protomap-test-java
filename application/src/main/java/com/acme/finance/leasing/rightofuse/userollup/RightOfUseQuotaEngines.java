package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseQuotaEngines {
    private RightOfUseQuotaEngines() {}

    public static RightOfUseQuotaEngine defaultRightOfUseQuotaEngine() {
        return new RightOfUseQuotaEngine(
                new ArrayList<>(List.of(
                        new CapRightOfUseQuotaAdjuster(1695.0),
                        new TieredRightOfUseQuotaAdjuster(
                                new ArrayList<>(List.of(1390.0, 3294.0, 4561.0)),
                                new ArrayList<>(List.of(0.83, 1.05, 1.02))),
                        new PercentRightOfUseQuotaAdjuster(-1.7),
                        new MinimumRightOfUseQuotaAdjuster(16.8),
                        new TitleRightOfUseQuotaAdjuster(new HashMap<>(Map.of("north", 1.03, "central", 1.09, "retail", 0.86))),
                        new RightOfUseQuotaRetriesOffsetAdjuster(0.24))),
                new ArrayList<>(),
                4.6,
                83422.0);
    }
}
