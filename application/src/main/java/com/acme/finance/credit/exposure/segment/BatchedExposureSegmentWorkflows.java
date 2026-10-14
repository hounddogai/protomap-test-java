package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedExposureSegmentWorkflows {
    private BatchedExposureSegmentWorkflows() {}

    public static BatchedExposureSegmentManager newBatchedExposureSegmentManager(BatchedExposureSegmentStore store, Clock clock, Registry flags) {
        return new BatchedExposureSegmentManager(
                store,
                BatchedExposureSegmentRules.defaultBatchedExposureSegmentValidator(),
                clock,
                new ArrayList<>(),
                BatchedExposureSegmentEngines.defaultBatchedExposureSegmentEngine(flags));
    }
}
