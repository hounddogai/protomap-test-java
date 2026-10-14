package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;

public final class RemeasurementScores {
    private RemeasurementScores() {}

    /** Starts a remeasurement score in status idle. */
    public static RemeasurementScore newRemeasurementScore(String code, String name) {
        return new RemeasurementScore(
                code,
                name,
                false,
                0,
                new ArrayList<>(),
                "",
                0.0,
                "",
                0.0,
                0,
                "",
                RemeasurementScoreStatus.IDLE);
    }
}
