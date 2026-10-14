package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public final class EliminationPreferenceEngines {
    private EliminationPreferenceEngines() {}

    public static EliminationPreferenceEngine defaultEliminationPreferenceEngine() {
        return new EliminationPreferenceEngine(
                new ArrayList<>(List.of(
                        new TieredEliminationPreferenceAdjuster(
                                new ArrayList<>(List.of(5635.0, 7936.0)),
                                new ArrayList<>(List.of(1.04, 1.07))),
                        new RoundingEliminationPreferenceAdjuster(0.1),
                        new PercentEliminationPreferenceAdjuster(21.7))),
                new ArrayList<>(),
                2.3,
                90958.9);
    }
}
