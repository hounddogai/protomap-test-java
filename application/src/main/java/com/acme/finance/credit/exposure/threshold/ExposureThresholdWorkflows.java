package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ExposureThresholdWorkflows {
    private ExposureThresholdWorkflows() {}

    public static ExposureThresholdManager newExposureThresholdManager(ExposureThresholdStore store, Clock clock, Registry flags) {
        return new ExposureThresholdManager(
                store,
                ExposureThresholdRules.defaultExposureThresholdValidator(),
                clock,
                new ArrayList<>(),
                ExposureThresholdEngines.defaultExposureThresholdEngine(flags));
    }
}
