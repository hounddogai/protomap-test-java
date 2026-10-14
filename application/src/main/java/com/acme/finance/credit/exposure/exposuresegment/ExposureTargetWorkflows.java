package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ExposureTargetWorkflows {
    private ExposureTargetWorkflows() {}

    public static ExposureTargetService newExposureTargetService(ExposureTargetStore store, Clock clock) {
        return new ExposureTargetService(
                store,
                ExposureTargetRules.defaultExposureTargetValidator(),
                clock,
                new ArrayList<>(),
                ExposureTargetEngines.defaultExposureTargetEngine());
    }
}
