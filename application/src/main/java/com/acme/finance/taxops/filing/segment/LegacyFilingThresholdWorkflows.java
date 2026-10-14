package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyFilingThresholdWorkflows {
    private LegacyFilingThresholdWorkflows() {}

    public static LegacyFilingThresholdWorkflow newLegacyFilingThresholdWorkflow(LegacyFilingThresholdStore store, Clock clock) {
        return new LegacyFilingThresholdWorkflow(
                store,
                LegacyFilingThresholdRules.defaultLegacyFilingThresholdValidator(),
                clock,
                new ArrayList<>(),
                LegacyFilingThresholdEngines.defaultLegacyFilingThresholdEngine());
    }
}
