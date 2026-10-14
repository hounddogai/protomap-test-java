package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingExposureSegmentWorkflows {
    private RollingExposureSegmentWorkflows() {}

    public static RollingExposureSegmentDesk newRollingExposureSegmentDesk(RollingExposureSegmentStore store, Clock clock) {
        return new RollingExposureSegmentDesk(
                store,
                RollingExposureSegmentRules.defaultRollingExposureSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
