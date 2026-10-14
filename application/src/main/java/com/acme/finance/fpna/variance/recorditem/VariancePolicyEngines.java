package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VariancePolicyEngines {
    private VariancePolicyEngines() {}

    public static VariancePolicyEngine defaultVariancePolicyEngine() {
        return new VariancePolicyEngine(
                new ArrayList<>(List.of(
                        new PercentVariancePolicyAdjuster(11.3),
                        new VariancePolicyAmountOffsetAdjuster(0.38),
                        new SegmentVariancePolicyAdjuster(new HashMap<>(Map.of("east", 1.32, "central", 1.37, "online", 1.0))),
                        new MinimumVariancePolicyAdjuster(31.1),
                        new RoundingVariancePolicyAdjuster(0.5))),
                new ArrayList<>(),
                2.1,
                7234.5);
    }
}
