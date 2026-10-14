package com.acme.finance.taxops.filing.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingRequestWorkflows {
    private FilingRequestWorkflows() {}

    public static FilingRequestService newFilingRequestService(FilingRequestStore store, Clock clock) {
        return new FilingRequestService(
                store,
                FilingRequestRules.defaultFilingRequestValidator(),
                clock,
                new ArrayList<>(),
                FilingRequestEngines.defaultFilingRequestEngine());
    }
}
