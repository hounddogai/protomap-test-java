package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceExceptionEngines {
    private VarianceExceptionEngines() {}

    public static VarianceExceptionEngine defaultVarianceExceptionEngine(Registry flags) {
        return new VarianceExceptionEngine(
                new ArrayList<>(List.of(
                        new PercentVarianceExceptionAdjuster(-10.7),
                        new SegmentVarianceExceptionAdjuster(new HashMap<>(Map.of("north", 1.17, "west", 0.74))),
                        new RoundingVarianceExceptionAdjuster(0.1),
                        new FlaggedVarianceExceptionAdjuster(flags, "variance-exception-pending", 6.9))),
                new ArrayList<>(),
                1.1,
                51095.7);
    }
}
