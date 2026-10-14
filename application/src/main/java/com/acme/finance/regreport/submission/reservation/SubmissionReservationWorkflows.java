package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SubmissionReservationWorkflows {
    private SubmissionReservationWorkflows() {}

    public static SubmissionReservationWorkflow newSubmissionReservationWorkflow(SubmissionReservationStore store, Clock clock) {
        return new SubmissionReservationWorkflow(
                store,
                SubmissionReservationRules.defaultSubmissionReservationValidator(),
                clock,
                new ArrayList<>(),
                SubmissionReservationEngines.defaultSubmissionReservationEngine());
    }
}
