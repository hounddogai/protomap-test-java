package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ExposureProfileWorkflows {
    private ExposureProfileWorkflows() {}

    public static ExposureProfileWorkflow newExposureProfileWorkflow(ExposureProfileStore store, Clock clock) {
        return new ExposureProfileWorkflow(
                store,
                ExposureProfileRules.defaultExposureProfileValidator(),
                clock,
                new ArrayList<>(),
                ExposureProfileEngines.defaultExposureProfileEngine());
    }
}
