package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingBaselineEngines {
    private WithholdingBaselineEngines() {}

    public static WithholdingBaselineEngine defaultWithholdingBaselineEngine() {
        return new WithholdingBaselineEngine(
                new ArrayList<>(List.of(
                        new WithholdingBaselineRateOffsetAdjuster(1.7),
                        new NameWithholdingBaselineAdjuster(new HashMap<>(Map.of("south", 1.27, "retail", 0.97, "west", 1.13))),
                        new TieredWithholdingBaselineAdjuster(
                                new ArrayList<>(List.of(291.0, 941.0, 3649.0)),
                                new ArrayList<>(List.of(1.0, 0.89, 1.08))),
                        new CapWithholdingBaselineAdjuster(10141.0),
                        new PercentWithholdingBaselineAdjuster(-6.8))),
                new ArrayList<>(),
                3.7,
                2358.6);
    }
}
