package com.acme.finance.credit.exposure.overrideitem;

import java.util.ArrayList;

public final class PendingExposureRollups {
    private PendingExposureRollups() {}

    /** Starts a pending exposure rollup in status proposed. */
    public static PendingExposureRollup newPendingExposureRollup(String code, String label) {
        return new PendingExposureRollup(
                code,
                label,
                0,
                0.0,
                0.0,
                0,
                new ArrayList<>(),
                0.0,
                "",
                0,
                "",
                PendingExposureRollupStatus.PROPOSED);
    }
}
