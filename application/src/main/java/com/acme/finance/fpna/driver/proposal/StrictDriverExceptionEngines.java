package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictDriverExceptionEngines {
    private StrictDriverExceptionEngines() {}

    public static StrictDriverExceptionEngine defaultStrictDriverExceptionEngine() {
        return new StrictDriverExceptionEngine(
                new ArrayList<>(List.of(
                        new StrictDriverExceptionStartsAtOffsetAdjuster(1.31),
                        new SegmentStrictDriverExceptionAdjuster(new HashMap<>(Map.of("north", 1.15))),
                        new TieredStrictDriverExceptionAdjuster(
                                new ArrayList<>(List.of(637.0, 4252.0, 5808.0)),
                                new ArrayList<>(List.of(0.89, 1.13, 0.81))),
                        new RoundingStrictDriverExceptionAdjuster(0.05))),
                new ArrayList<>(),
                0.3,
                65544.8);
    }
}
