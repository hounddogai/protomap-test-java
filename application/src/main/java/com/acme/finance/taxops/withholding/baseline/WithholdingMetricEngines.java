package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingMetricEngines {
    private WithholdingMetricEngines() {}

    public static WithholdingMetricEngine defaultWithholdingMetricEngine(Registry flags) {
        return new WithholdingMetricEngine(
                new ArrayList<>(List.of(
                        new NameWithholdingMetricAdjuster(new HashMap<>(Map.of("north", 0.91, "central", 1.04, "south", 0.92))),
                        new FlaggedWithholdingMetricAdjuster(flags, "withholding-metric-adaptive", 9.6),
                        new TieredWithholdingMetricAdjuster(
                                new ArrayList<>(List.of(278.0, 1252.0, 8706.0, 8927.0)),
                                new ArrayList<>(List.of(0.91, 1.2, 0.94, 1.14))),
                        new CapWithholdingMetricAdjuster(8931.0),
                        new MinimumWithholdingMetricAdjuster(3.8))),
                new ArrayList<>(),
                3.7,
                50501.5);
    }
}
