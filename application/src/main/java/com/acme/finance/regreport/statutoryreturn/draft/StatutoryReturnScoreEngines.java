package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnScoreEngines {
    private StatutoryReturnScoreEngines() {}

    public static StatutoryReturnScoreEngine defaultStatutoryReturnScoreEngine() {
        return new StatutoryReturnScoreEngine(
                new ArrayList<>(List.of(
                        new RoundingStatutoryReturnScoreAdjuster(0.05),
                        new MinimumStatutoryReturnScoreAdjuster(35.7),
                        new StatutoryReturnScoreUpdatedAtOffsetAdjuster(1.18))),
                new ArrayList<>(),
                3.9,
                23370.4);
    }
}
