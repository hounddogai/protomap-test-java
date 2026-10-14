package com.acme.finance.fpna.variance.variancebundle;

import java.util.HashMap;

public final class StrictVarianceThresholds {
    private StrictVarianceThresholds() {}

    /** Starts a strict variance threshold in status new. */
    public static StrictVarianceThreshold newStrictVarianceThreshold(String code, String name) {
        return new StrictVarianceThreshold(
                code,
                name,
                false,
                new HashMap<>(),
                "",
                0.0,
                "",
                0.0,
                0.0,
                StrictVarianceThresholdStatus.NEW);
    }
}
