package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingMappingWorkflows {
    private FilingMappingWorkflows() {}

    public static FilingMappingWorkflow newFilingMappingWorkflow(FilingMappingStore store, Clock clock) {
        return new FilingMappingWorkflow(
                store,
                FilingMappingRules.defaultFilingMappingValidator(),
                clock,
                new ArrayList<>());
    }
}
