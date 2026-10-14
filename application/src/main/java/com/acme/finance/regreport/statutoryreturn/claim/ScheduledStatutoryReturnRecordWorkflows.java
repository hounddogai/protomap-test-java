package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledStatutoryReturnRecordWorkflows {
    private ScheduledStatutoryReturnRecordWorkflows() {}

    public static ScheduledStatutoryReturnRecordWorkflow newScheduledStatutoryReturnRecordWorkflow(ScheduledStatutoryReturnRecordStore store, Clock clock) {
        return new ScheduledStatutoryReturnRecordWorkflow(
                store,
                ScheduledStatutoryReturnRecordRules.defaultScheduledStatutoryReturnRecordValidator(),
                clock,
                new ArrayList<>(),
                ScheduledStatutoryReturnRecordEngines.defaultScheduledStatutoryReturnRecordEngine());
    }
}
