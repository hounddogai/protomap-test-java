package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedExposureRecordWorkflows {
    private CappedExposureRecordWorkflows() {}

    public static CappedExposureRecordCoordinator newCappedExposureRecordCoordinator(CappedExposureRecordStore store, Clock clock, Registry flags) {
        return new CappedExposureRecordCoordinator(
                store,
                CappedExposureRecordRules.defaultCappedExposureRecordValidator(),
                clock,
                new ArrayList<>(),
                CappedExposureRecordEngines.defaultCappedExposureRecordEngine(flags));
    }
}
