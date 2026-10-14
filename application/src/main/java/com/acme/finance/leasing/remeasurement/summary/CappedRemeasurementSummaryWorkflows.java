package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedRemeasurementSummaryWorkflows {
    private CappedRemeasurementSummaryWorkflows() {}

    public static CappedRemeasurementSummaryManager newCappedRemeasurementSummaryManager(CappedRemeasurementSummaryStore store, Clock clock) {
        return new CappedRemeasurementSummaryManager(
                store,
                CappedRemeasurementSummaryRules.defaultCappedRemeasurementSummaryValidator(),
                clock,
                new ArrayList<>(),
                CappedRemeasurementSummaryEngines.defaultCappedRemeasurementSummaryEngine());
    }
}
