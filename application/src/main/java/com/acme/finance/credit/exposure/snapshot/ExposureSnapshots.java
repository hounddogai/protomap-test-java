package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;
import java.util.HashMap;

public final class ExposureSnapshots {
    private ExposureSnapshots() {}

    /** Starts a exposure snapshot in status new. */
    public static ExposureSnapshot newExposureSnapshot(String code, String name) {
        return new ExposureSnapshot(
                code,
                name,
                0.0,
                0.0,
                "",
                0.0,
                new ArrayList<>(),
                new HashMap<>(),
                "",
                ExposureSnapshotStatus.NEW);
    }
}
