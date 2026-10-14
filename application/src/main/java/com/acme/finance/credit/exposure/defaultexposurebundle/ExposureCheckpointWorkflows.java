package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ExposureCheckpointWorkflows {
    private ExposureCheckpointWorkflows() {}

    public static ExposureCheckpointDesk newExposureCheckpointDesk(ExposureCheckpointStore store, Clock clock) {
        return new ExposureCheckpointDesk(
                store,
                ExposureCheckpointRules.defaultExposureCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
