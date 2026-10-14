package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingAllocationWorkflows {
    private FilingAllocationWorkflows() {}

    public static FilingAllocationService newFilingAllocationService(FilingAllocationStore store, Clock clock) {
        return new FilingAllocationService(
                store,
                FilingAllocationRules.defaultFilingAllocationValidator(),
                clock,
                new ArrayList<>(),
                FilingAllocationEngines.defaultFilingAllocationEngine());
    }
}
