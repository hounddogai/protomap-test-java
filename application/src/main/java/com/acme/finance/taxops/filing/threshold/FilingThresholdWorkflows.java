package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingThresholdWorkflows {
    private FilingThresholdWorkflows() {}

    public static FilingThresholdWorkflow newFilingThresholdWorkflow(FilingThresholdStore store, Clock clock) {
        return new FilingThresholdWorkflow(
                store,
                FilingThresholdRules.defaultFilingThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
