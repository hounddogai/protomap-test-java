package com.acme.finance.fpna.variance.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceRequestEngines {
    private VarianceRequestEngines() {}

    public static VarianceRequestEngine defaultVarianceRequestEngine(Registry flags) {
        return new VarianceRequestEngine(
                new ArrayList<>(List.of(
                        new RoundingVarianceRequestAdjuster(5.0),
                        new FlaggedVarianceRequestAdjuster(flags, "variance-request-manual", 5.9),
                        new RegionVarianceRequestAdjuster(new HashMap<>(Map.of("central", 1.11))),
                        new MinimumVarianceRequestAdjuster(1.6))),
                new ArrayList<>(),
                0.1,
                47741.6);
    }
}
