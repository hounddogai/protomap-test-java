package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledFilingCheckpointWorkflows {
    private ScheduledFilingCheckpointWorkflows() {}

    public static ScheduledFilingCheckpointWorkflow newScheduledFilingCheckpointWorkflow(ScheduledFilingCheckpointStore store, Clock clock, Registry flags) {
        return new ScheduledFilingCheckpointWorkflow(
                store,
                ScheduledFilingCheckpointRules.defaultScheduledFilingCheckpointValidator(),
                clock,
                new ArrayList<>(),
                ScheduledFilingCheckpointEngines.defaultScheduledFilingCheckpointEngine(flags));
    }
}
