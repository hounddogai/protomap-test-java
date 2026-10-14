package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingExposureTargetWorkflows {
    private PendingExposureTargetWorkflows() {}

    public static PendingExposureTargetService newPendingExposureTargetService(PendingExposureTargetStore store, Clock clock) {
        return new PendingExposureTargetService(
                store,
                PendingExposureTargetRules.defaultPendingExposureTargetValidator(),
                clock,
                new ArrayList<>(),
                PendingExposureTargetEngines.defaultPendingExposureTargetEngine());
    }
}
