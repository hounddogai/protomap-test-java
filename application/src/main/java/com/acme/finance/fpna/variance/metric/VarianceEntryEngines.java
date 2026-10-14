package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceEntryEngines {
    private VarianceEntryEngines() {}

    public static VarianceEntryEngine defaultVarianceEntryEngine() {
        return new VarianceEntryEngine(
                new ArrayList<>(List.of(
                        new MinimumVarianceEntryAdjuster(3.3),
                        new PercentVarianceEntryAdjuster(14.5),
                        new SourceVarianceEntryAdjuster(new HashMap<>(Map.of("retail", 1.09))))),
                new ArrayList<>(),
                4.9,
                38553.9);
    }
}
