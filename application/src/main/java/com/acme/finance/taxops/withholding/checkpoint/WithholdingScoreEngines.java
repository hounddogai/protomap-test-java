package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingScoreEngines {
    private WithholdingScoreEngines() {}

    public static WithholdingScoreEngine defaultWithholdingScoreEngine() {
        return new WithholdingScoreEngine(
                new ArrayList<>(List.of(
                        new TieredWithholdingScoreAdjuster(
                                new ArrayList<>(List.of(4945.0, 5958.0, 6988.0)),
                                new ArrayList<>(List.of(0.94, 0.94, 0.89))),
                        new PercentWithholdingScoreAdjuster(5.5),
                        new RoundingWithholdingScoreAdjuster(0.5),
                        new LabelWithholdingScoreAdjuster(new HashMap<>(Map.of("south", 1.03))),
                        new MinimumWithholdingScoreAdjuster(5.5),
                        new CapWithholdingScoreAdjuster(43991.0))),
                new ArrayList<>(),
                3.6,
                32360.1);
    }
}
