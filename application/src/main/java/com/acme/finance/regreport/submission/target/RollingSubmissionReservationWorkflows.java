package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingSubmissionReservationWorkflows {
    private RollingSubmissionReservationWorkflows() {}

    public static RollingSubmissionReservationWorkflow newRollingSubmissionReservationWorkflow(RollingSubmissionReservationStore store, Clock clock, Registry flags) {
        return new RollingSubmissionReservationWorkflow(
                store,
                RollingSubmissionReservationRules.defaultRollingSubmissionReservationValidator(),
                clock,
                new ArrayList<>(),
                RollingSubmissionReservationEngines.defaultRollingSubmissionReservationEngine(flags));
    }
}
