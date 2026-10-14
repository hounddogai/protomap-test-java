package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingDriverSummaryWorkflows {
    private PendingDriverSummaryWorkflows() {}

    public static PendingDriverSummaryService newPendingDriverSummaryService(PendingDriverSummaryStore store, Clock clock) {
        return new PendingDriverSummaryService(
                store,
                PendingDriverSummaryRules.defaultPendingDriverSummaryValidator(),
                clock,
                new ArrayList<>());
    }
}
