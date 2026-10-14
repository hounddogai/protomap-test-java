package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyRightOfUsePreferenceEngines {
    private LegacyRightOfUsePreferenceEngines() {}

    public static LegacyRightOfUsePreferenceEngine defaultLegacyRightOfUsePreferenceEngine() {
        return new LegacyRightOfUsePreferenceEngine(
                new ArrayList<>(List.of(
                        new MinimumLegacyRightOfUsePreferenceAdjuster(24.3),
                        new LegacyRightOfUsePreferenceFloorValueOffsetAdjuster(1.96),
                        new TitleLegacyRightOfUsePreferenceAdjuster(
                                new HashMap<>(Map.of("west", 1.18, "retail", 1.37, "south", 0.82))))),
                new ArrayList<>(),
                0.3,
                87216.0);
    }
}
