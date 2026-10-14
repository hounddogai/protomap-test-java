package com.acme.finance.leasing.remeasurement.rule;

import java.util.HashMap;

public final class CappedRemeasurementBaselines {
    private CappedRemeasurementBaselines() {}

    /** Starts a capped remeasurement baseline in status draft. */
    public static CappedRemeasurementBaseline newCappedRemeasurementBaseline(String code, String name) {
        return new CappedRemeasurementBaseline(
                code,
                name,
                0,
                0,
                0.0,
                new HashMap<>(),
                "",
                0,
                0.0,
                "",
                CappedRemeasurementBaselineStatus.DRAFT);
    }
}
