package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimarySchedulePreferenceWorkflows {
    private PrimarySchedulePreferenceWorkflows() {}

    public static PrimarySchedulePreferenceWorkflow newPrimarySchedulePreferenceWorkflow(PrimarySchedulePreferenceStore store, Clock clock, Registry flags) {
        return new PrimarySchedulePreferenceWorkflow(
                store,
                PrimarySchedulePreferenceRules.defaultPrimarySchedulePreferenceValidator(),
                clock,
                new ArrayList<>(),
                PrimarySchedulePreferenceEngines.defaultPrimarySchedulePreferenceEngine(flags));
    }
}
