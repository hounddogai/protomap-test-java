package com.acme.finance.leasing.renewal.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalExceptionEngines {
    private RenewalExceptionEngines() {}

    public static RenewalExceptionEngine defaultRenewalExceptionEngine() {
        return new RenewalExceptionEngine(
                new ArrayList<>(List.of(
                        new TieredRenewalExceptionAdjuster(
                                new ArrayList<>(List.of(49.0, 3392.0, 8714.0, 9290.0)),
                                new ArrayList<>(List.of(1.02, 0.92, 1.2, 0.88))),
                        new TitleRenewalExceptionAdjuster(new HashMap<>(Map.of("north", 1.32, "central", 1.02))),
                        new CapRenewalExceptionAdjuster(774.0),
                        new RenewalExceptionPriorityOffsetAdjuster(1.67),
                        new RoundingRenewalExceptionAdjuster(1.0),
                        new PercentRenewalExceptionAdjuster(-5.5))),
                new ArrayList<>(),
                4.6,
                75060.1);
    }
}
