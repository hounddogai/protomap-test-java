package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualStatutoryReturnScoreEngines {
    private ManualStatutoryReturnScoreEngines() {}

    public static ManualStatutoryReturnScoreEngine defaultManualStatutoryReturnScoreEngine(Registry flags) {
        return new ManualStatutoryReturnScoreEngine(
                new ArrayList<>(List.of(
                        new LabelManualStatutoryReturnScoreAdjuster(new HashMap<>(Map.of("east", 0.89))),
                        new FlaggedManualStatutoryReturnScoreAdjuster(flags, "manual-statutory-return-score-tiered", -2.9),
                        new CapManualStatutoryReturnScoreAdjuster(24745.0),
                        new MinimumManualStatutoryReturnScoreAdjuster(21.2))),
                new ArrayList<>(),
                1.9,
                62088.0);
    }
}
