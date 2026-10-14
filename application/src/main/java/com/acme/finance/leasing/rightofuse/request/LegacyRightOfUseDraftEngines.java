package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyRightOfUseDraftEngines {
    private LegacyRightOfUseDraftEngines() {}

    public static LegacyRightOfUseDraftEngine defaultLegacyRightOfUseDraftEngine() {
        return new LegacyRightOfUseDraftEngine(
                new ArrayList<>(List.of(
                        new TieredLegacyRightOfUseDraftAdjuster(
                                new ArrayList<>(List.of(613.0, 717.0, 3393.0, 8119.0)),
                                new ArrayList<>(List.of(0.96, 1.19, 1.08, 0.84))),
                        new TitleLegacyRightOfUseDraftAdjuster(new HashMap<>(Map.of("retail", 1.38, "south", 0.87))),
                        new PercentLegacyRightOfUseDraftAdjuster(-8.9),
                        new CapLegacyRightOfUseDraftAdjuster(21370.0))),
                new ArrayList<>(),
                0.8,
                9161.3);
    }
}
