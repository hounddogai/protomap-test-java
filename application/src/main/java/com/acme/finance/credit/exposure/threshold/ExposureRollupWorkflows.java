package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ExposureRollupWorkflows {
    private ExposureRollupWorkflows() {}

    public static ExposureRollupDesk newExposureRollupDesk(ExposureRollupStore store, Clock clock) {
        return new ExposureRollupDesk(
                store,
                ExposureRollupRules.defaultExposureRollupValidator(),
                clock,
                new ArrayList<>(),
                ExposureRollupEngines.defaultExposureRollupEngine());
    }
}
