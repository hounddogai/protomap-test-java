package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.ArrayList;

public final class ExposureCheckpoints {
    private ExposureCheckpoints() {}

    /** Starts a exposure checkpoint in status requested. */
    public static ExposureCheckpoint newExposureCheckpoint(String code, String title) {
        return new ExposureCheckpoint(
                code,
                title,
                "",
                0,
                "",
                new ArrayList<>(),
                0,
                0,
                0,
                false,
                ExposureCheckpointStatus.REQUESTED);
    }
}
