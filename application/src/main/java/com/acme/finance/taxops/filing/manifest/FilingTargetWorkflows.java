package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingTargetWorkflows {
    private FilingTargetWorkflows() {}

    public static FilingTargetWorkflow newFilingTargetWorkflow(FilingTargetStore store, Clock clock) {
        return new FilingTargetWorkflow(
                store,
                FilingTargetRules.defaultFilingTargetValidator(),
                clock,
                new ArrayList<>(),
                FilingTargetEngines.defaultFilingTargetEngine());
    }
}
