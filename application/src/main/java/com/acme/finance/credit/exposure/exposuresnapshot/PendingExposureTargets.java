package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.HashMap;

public final class PendingExposureTargets {
    private PendingExposureTargets() {}

    /** Starts a pending exposure target in status draft. */
    public static PendingExposureTarget newPendingExposureTarget(String code, String title) {
        return new PendingExposureTarget(code, title, new HashMap<>(), 0, "", PendingExposureTargetStatus.DRAFT);
    }
}
