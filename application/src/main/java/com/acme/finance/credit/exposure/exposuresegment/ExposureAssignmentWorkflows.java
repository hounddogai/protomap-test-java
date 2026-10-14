package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ExposureAssignmentWorkflows {
    private ExposureAssignmentWorkflows() {}

    public static ExposureAssignmentManager newExposureAssignmentManager(ExposureAssignmentStore store, Clock clock) {
        return new ExposureAssignmentManager(
                store,
                ExposureAssignmentRules.defaultExposureAssignmentValidator(),
                clock,
                new ArrayList<>(),
                ExposureAssignmentEngines.defaultExposureAssignmentEngine());
    }
}
